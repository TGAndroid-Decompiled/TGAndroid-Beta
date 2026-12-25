package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;
public final class v32 extends e14 {
    public boolean g0;
    public int h0;
    public int i0;
    public ValueAnimator j0;
    public final y42 k0;

    public v32(y42 y42Var, Context context, h42 h42Var, z6c z6cVar) {
        super(context, h42Var, null, 1, true, z6cVar);
        this.k0 = y42Var;
    }

    @Override
    public final void c() {
        this.k0.P1.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.g0) {
            r04 editText = this.k0.Q1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.i0 - editText.getScrollY()) + (this.h0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new gm(this, editText, (byte) 8));
            ValueAnimator valueAnimator = this.j0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.j0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(k93.f);
            ofFloat.start();
            this.g0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void f() {
        super/*o00*/.dismiss();
    }

    @Override
    public final void g() {
        super.g();
        n94 emojiView = getEmojiView();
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
        if (eVar instanceof wx1) {
            wx1.L6(menu, ((wx1) eVar).h, true, true, true, true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        y42 y42Var = this.k0;
        v32 v32Var = y42Var.Q1;
        if (!y42Var.D2) {
            if (motionEvent.getX() > v32Var.getEditText().getLeft() && motionEvent.getX() < v32Var.getEditText().getRight() && motionEvent.getY() > v32Var.getEditText().getTop() && motionEvent.getY() < v32Var.getEditText().getBottom()) {
                y42Var.A0(v32Var.getEditText(), true);
            } else {
                y42Var.A0(v32Var.getEditText(), false);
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
        y42 y42Var = this.k0;
        s32 s32Var = y42Var.P1;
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
        if (!y42Var.k1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            }
            y42Var.Z0(z);
        }
        y42Var.d3 = s32Var.getTop() + y42Var.r3.a + y42Var.c3;
        s32Var.invalidate();
        y42Var.l1();
    }

    @Override
    public final void x() {
        this.k0.t3 = true;
    }
}
