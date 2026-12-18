package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;
public final class a32 extends yz3 {
    public boolean g0;
    public int h0;
    public int i0;
    public ValueAnimator j0;
    public final d42 k0;

    public a32(d42 d42Var, Context context, m32 m32Var, f6c f6cVar) {
        super(context, m32Var, null, 1, true, f6cVar);
        this.k0 = d42Var;
    }

    @Override
    public final void c() {
        this.k0.P1.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.g0) {
            lz3 editText = this.k0.Q1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.i0 - editText.getScrollY()) + (this.h0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new gl(this, editText, (byte) 8));
            ValueAnimator valueAnimator = this.j0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.j0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(i83.f);
            ofFloat.start();
            this.g0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void f() {
        super/*mz*/.dismiss();
    }

    @Override
    public final void g() {
        super.g();
        i84 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.A0 = false;
            emojiView.z2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.k0.W.e);
        }
    }

    @Override
    public final void j(ActionMode actionMode, Menu menu) {
        e eVar = this.k0.n1;
        if (eVar instanceof zw1) {
            zw1.K6(menu, ((zw1) eVar).h, true, true, true, true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        d42 d42Var = this.k0;
        a32 a32Var = d42Var.Q1;
        if (!d42Var.D2) {
            if (motionEvent.getX() > a32Var.getEditText().getLeft() && motionEvent.getX() < a32Var.getEditText().getRight() && motionEvent.getY() > a32Var.getEditText().getTop() && motionEvent.getY() < a32Var.getEditText().getBottom()) {
                d42Var.A0(a32Var.getEditText(), true);
            } else {
                d42Var.A0(a32Var.getEditText(), false);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.k0.l1();
    }

    @Override
    public final void r() {
        this.k0.i1();
    }

    @Override
    public final void t(int i, int i2) {
        d42 d42Var = this.k0;
        x22 x22Var = d42Var.P1;
        boolean z = false;
        if (!TextUtils.isEmpty(getEditText().getText())) {
            this.g0 = true;
            this.h0 = getEditText().getMeasuredHeight();
            this.i0 = getEditText().getScrollY();
            invalidate();
        } else {
            getEditText().animate().cancel();
            getEditText().setOffsetY(0.0f);
            this.g0 = false;
        }
        if (!d42Var.k1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            }
            d42Var.Z0(z);
        }
        d42Var.d3 = x22Var.getTop() + d42Var.r3.a + d42Var.c3;
        x22Var.invalidate();
        d42Var.l1();
    }

    @Override
    public final void x() {
        this.k0.t3 = true;
    }
}
