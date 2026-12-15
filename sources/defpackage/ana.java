package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
public final class ana extends mx3 {
    public boolean d0;
    public int e0;
    public int f0;
    public ValueAnimator g0;
    public final wna h0;

    public ana(wna wnaVar, Context context, hna hnaVar, cyb cybVar) {
        super(context, hnaVar, null, 1, true, cybVar);
        this.h0 = wnaVar;
    }

    @Override
    public final void c() {
        this.h0.O0();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.d0) {
            yw3 editText = this.h0.j1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.f0 - editText.getScrollY()) + (this.e0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new gaa(editText, (byte) 7));
            ValueAnimator valueAnimator = this.g0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.g0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(f73.f);
            ofFloat.start();
            this.d0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void g() {
        super.g();
        p54 emojiView = getEmojiView();
        wna wnaVar = this.h0;
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(wnaVar.x2.d);
        }
        FrameLayout frameLayout = wnaVar.T1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        zma zmaVar = wnaVar.i1;
        if (zmaVar != null) {
            zmaVar.bringToFront();
        }
        zma zmaVar2 = wnaVar.l1;
        if (zmaVar2 != null) {
            zmaVar2.bringToFront();
        }
    }

    @Override
    public final void t(int i, int i2) {
        wna wnaVar = this.h0;
        zma zmaVar = wnaVar.i1;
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
        wnaVar.m2 = zmaVar.getTop() + wnaVar.l2;
        zmaVar.invalidate();
    }
}
