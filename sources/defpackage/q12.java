package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;
public final class q12 extends qv3 {
    public boolean W;
    public int a0;
    public int b0;
    public ValueAnimator c0;
    public final o22 d0;

    public q12(o22 o22Var, Context context, b22 b22Var, wqb wqbVar) {
        super(context, b22Var, null, 1, true, wqbVar);
        this.d0 = o22Var;
    }

    @Override
    public final void c(float f) {
        o22 o22Var = this.d0;
        o22Var.d4 = f;
        l12 l12Var = o22Var.A2;
        l12Var.setTranslationY(f);
        l12Var.invalidate();
        o22Var.O0();
        o22Var.I1(o22Var.v2, 0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.W) {
            gv3 editText = this.d0.B2.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.b0 - editText.getScrollY()) + (this.a0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new ll(this, editText, (byte) 7));
            ValueAnimator valueAnimator = this.c0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.c0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(r53.f);
            ofFloat.start();
            this.W = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void e() {
        super/*my0*/.dismiss();
    }

    @Override
    public final void f() {
        super.f();
        t34 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(hm.n);
        }
    }

    @Override
    public final void i(ActionMode actionMode, Menu menu) {
        e eVar = this.d0.Z1;
        if (eVar instanceof zv1) {
            zv1.E6(menu, ((zv1) eVar).h, true, true, true, true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        o22 o22Var = this.d0;
        q12 q12Var = o22Var.B2;
        if (!o22Var.r3) {
            if (motionEvent.getX() > q12Var.getEditText().getLeft() && motionEvent.getX() < q12Var.getEditText().getRight() && motionEvent.getY() > q12Var.getEditText().getTop() && motionEvent.getY() < q12Var.getEditText().getBottom()) {
                o22Var.d1(q12Var.getEditText(), true);
            } else {
                o22Var.d1(q12Var.getEditText(), false);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.d0.F1();
    }

    @Override
    public final void q(int i, int i2) {
        o22 o22Var = this.d0;
        l12 l12Var = o22Var.A2;
        boolean z = false;
        if (!TextUtils.isEmpty(getEditText().getText())) {
            this.W = true;
            this.a0 = getEditText().getMeasuredHeight();
            this.b0 = getEditText().getScrollY();
            invalidate();
        } else {
            getEditText().animate().cancel();
            getEditText().setOffsetY(0.0f);
            this.W = false;
        }
        if (!o22Var.W1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            }
            o22Var.x1(z);
        }
        o22Var.T3 = l12Var.getTop() + o22Var.S3;
        l12Var.invalidate();
        o22Var.F1();
    }
}
