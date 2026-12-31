package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;
public final class s02 extends jw3 {
    public boolean g0;
    public int h0;
    public int i0;
    public ValueAnimator j0;
    public final s12 k0;

    public s02(s12 s12Var, Context context, c12 c12Var, wue wueVar) {
        super(context, c12Var, null, 1, true, wueVar);
        this.k0 = s12Var;
    }

    @Override
    public final void c() {
        this.k0.P1.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.g0) {
            xv3 editText = this.k0.Q1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.i0 - editText.getScrollY()) + (this.h0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new tl(this, editText, (byte) 8));
            ValueAnimator valueAnimator = this.j0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.j0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(t43.f);
            ofFloat.start();
            this.g0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void f() {
        super/*tz*/.dismiss();
    }

    @Override
    public final void g() {
        super.g();
        w34 emojiView = getEmojiView();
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
        if (eVar instanceof wu1) {
            wu1.M6(menu, ((wu1) eVar).h, true, true, true, true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        s12 s12Var = this.k0;
        s02 s02Var = s12Var.Q1;
        if (!s12Var.D2) {
            if (motionEvent.getX() > s02Var.getEditText().getLeft() && motionEvent.getX() < s02Var.getEditText().getRight() && motionEvent.getY() > s02Var.getEditText().getTop() && motionEvent.getY() < s02Var.getEditText().getBottom()) {
                s12Var.z0(s02Var.getEditText(), true);
            } else {
                s12Var.z0(s02Var.getEditText(), false);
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
        s12 s12Var = this.k0;
        p02 p02Var = s12Var.P1;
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
        if (!s12Var.k1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            }
            s12Var.Z0(z);
        }
        s12Var.d3 = p02Var.getTop() + s12Var.r3.a + s12Var.c3;
        p02Var.invalidate();
        s12Var.l1();
    }

    @Override
    public final void x() {
        this.k0.t3 = true;
    }
}
