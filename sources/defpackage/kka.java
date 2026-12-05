package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
public final class kka extends pw3 {
    public boolean d0;
    public int e0;
    public int f0;
    public ValueAnimator g0;
    public final fla h0;

    public kka(fla flaVar, Context context, rka rkaVar, hvb hvbVar) {
        super(context, rkaVar, null, 1, true, hvbVar);
        this.h0 = flaVar;
    }

    @Override
    public final void c() {
        this.h0.O0();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.d0) {
            bw3 editText = this.h0.j1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.f0 - editText.getScrollY()) + (this.e0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new saa(editText, (byte) 4));
            ValueAnimator valueAnimator = this.g0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.g0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(j63.f);
            ofFloat.start();
            this.d0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void g() {
        super.g();
        s44 emojiView = getEmojiView();
        fla flaVar = this.h0;
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(flaVar.x2.d);
        }
        FrameLayout frameLayout = flaVar.T1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        jka jkaVar = flaVar.i1;
        if (jkaVar != null) {
            jkaVar.bringToFront();
        }
        jka jkaVar2 = flaVar.l1;
        if (jkaVar2 != null) {
            jkaVar2.bringToFront();
        }
    }

    @Override
    public final void t(int i, int i2) {
        fla flaVar = this.h0;
        jka jkaVar = flaVar.i1;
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
        flaVar.m2 = jkaVar.getTop() + flaVar.l2;
        jkaVar.invalidate();
    }
}
