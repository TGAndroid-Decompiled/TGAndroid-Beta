package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
public final class kia extends tv3 {
    public boolean d0;
    public int e0;
    public int f0;
    public ValueAnimator g0;
    public final fja h0;

    public kia(fja fjaVar, Context context, ria riaVar, vsb vsbVar) {
        super(context, riaVar, null, 1, true, vsbVar);
        this.h0 = fjaVar;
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
            ofFloat.addUpdateListener(new jia(editText, (byte) 0));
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
        fja fjaVar = this.h0;
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(fjaVar.x2.d);
        }
        FrameLayout frameLayout = fjaVar.T1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        iia iiaVar = fjaVar.i1;
        if (iiaVar != null) {
            iiaVar.bringToFront();
        }
        iia iiaVar2 = fjaVar.l1;
        if (iiaVar2 != null) {
            iiaVar2.bringToFront();
        }
    }

    @Override
    public final void t(int i, int i2) {
        fja fjaVar = this.h0;
        iia iiaVar = fjaVar.i1;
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
        fjaVar.m2 = iiaVar.getTop() + fjaVar.l2;
        iiaVar.invalidate();
    }
}
