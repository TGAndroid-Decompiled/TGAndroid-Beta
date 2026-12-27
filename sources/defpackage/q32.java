package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;
public final class q32 extends b14 {
    public boolean g0;
    public int h0;
    public int i0;
    public ValueAnimator j0;
    public final t42 k0;

    public q32(t42 t42Var, Context context, c42 c42Var, krd krdVar) {
        super(context, c42Var, null, 1, true, krdVar);
        this.k0 = t42Var;
    }

    @Override
    public final void c() {
        this.k0.P1.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.g0) {
            o04 editText = this.k0.Q1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.i0 - editText.getScrollY()) + (this.h0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new em(this, editText, (byte) 8));
            ValueAnimator valueAnimator = this.j0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.j0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(d93.f);
            ofFloat.start();
            this.g0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void f() {
        super/*m00*/.dismiss();
    }

    @Override
    public final void g() {
        super.g();
        j94 emojiView = getEmojiView();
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
        if (eVar instanceof rx1) {
            rx1.M6(menu, ((rx1) eVar).h, true, true, true, true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        t42 t42Var = this.k0;
        q32 q32Var = t42Var.Q1;
        if (!t42Var.D2) {
            if (motionEvent.getX() > q32Var.getEditText().getLeft() && motionEvent.getX() < q32Var.getEditText().getRight() && motionEvent.getY() > q32Var.getEditText().getTop() && motionEvent.getY() < q32Var.getEditText().getBottom()) {
                t42Var.A0(q32Var.getEditText(), true);
            } else {
                t42Var.A0(q32Var.getEditText(), false);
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
        t42 t42Var = this.k0;
        n32 n32Var = t42Var.P1;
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
        if (!t42Var.k1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            }
            t42Var.Z0(z);
        }
        t42Var.d3 = n32Var.getTop() + t42Var.r3.a + t42Var.c3;
        n32Var.invalidate();
        t42Var.l1();
    }

    @Override
    public final void x() {
        this.k0.t3 = true;
    }
}
