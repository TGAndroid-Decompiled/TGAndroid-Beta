package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;
public final class v12 extends zx3 {
    public boolean g0;
    public int h0;
    public int i0;
    public ValueAnimator j0;
    public final v22 k0;

    public v12(v22 v22Var, Context context, f22 f22Var, wie wieVar) {
        super(context, f22Var, null, 1, true, wieVar);
        this.k0 = v22Var;
    }

    @Override
    public final void c() {
        this.k0.P1.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.g0) {
            nx3 editText = this.k0.Q1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.i0 - editText.getScrollY()) + (this.h0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new rl(this, editText, (byte) 8));
            ValueAnimator valueAnimator = this.j0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.j0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(h63.f);
            ofFloat.start();
            this.g0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void f() {
        super/*xz*/.dismiss();
    }

    @Override
    public final void g() {
        super.g();
        t54 emojiView = getEmojiView();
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
        if (eVar instanceof yv1) {
            yv1.M6(menu, ((yv1) eVar).h, true, true, true, true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        v22 v22Var = this.k0;
        v12 v12Var = v22Var.Q1;
        if (!v22Var.D2) {
            if (motionEvent.getX() > v12Var.getEditText().getLeft() && motionEvent.getX() < v12Var.getEditText().getRight() && motionEvent.getY() > v12Var.getEditText().getTop() && motionEvent.getY() < v12Var.getEditText().getBottom()) {
                v22Var.A0(v12Var.getEditText(), true);
            } else {
                v22Var.A0(v12Var.getEditText(), false);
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
        v22 v22Var = this.k0;
        s12 s12Var = v22Var.P1;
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
        if (!v22Var.k1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            }
            v22Var.Z0(z);
        }
        v22Var.d3 = s12Var.getTop() + v22Var.r3.a + v22Var.c3;
        s12Var.invalidate();
        v22Var.l1();
    }

    @Override
    public final void x() {
        this.k0.t3 = true;
    }
}
