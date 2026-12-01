package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
public final class oia extends tv3 {
    public boolean d0;
    public int e0;
    public int f0;
    public ValueAnimator g0;
    public final jja h0;

    public oia(jja jjaVar, Context context, via viaVar, atb atbVar) {
        super(context, viaVar, null, 1, true, atbVar);
        this.h0 = jjaVar;
    }

    @Override
    public final void c() {
        this.h0.O0();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.d0) {
            fv3 editText = this.h0.j1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.f0 - editText.getScrollY()) + (this.e0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new nia(editText, (byte) 0));
            ValueAnimator valueAnimator = this.g0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.g0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(q53.f);
            ofFloat.start();
            this.d0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void g() {
        super.g();
        w34 emojiView = getEmojiView();
        jja jjaVar = this.h0;
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(jjaVar.x2.d);
        }
        FrameLayout frameLayout = jjaVar.T1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        mia miaVar = jjaVar.i1;
        if (miaVar != null) {
            miaVar.bringToFront();
        }
        mia miaVar2 = jjaVar.l1;
        if (miaVar2 != null) {
            miaVar2.bringToFront();
        }
    }

    @Override
    public final void t(int i, int i2) {
        jja jjaVar = this.h0;
        mia miaVar = jjaVar.i1;
        if (!TextUtils.isEmpty(getEditText().getText())) {
            this.d0 = true;
            this.e0 = getEditText().getMeasuredHeight();
            this.f0 = getEditText().getScrollY();
            invalidate();
        } else {
            getEditText().animate().cancel();
            getEditText().setOffsetY(0.0f);
            this.d0 = false;
        }
        jjaVar.m2 = miaVar.getTop() + jjaVar.l2;
        miaVar.invalidate();
    }
}
