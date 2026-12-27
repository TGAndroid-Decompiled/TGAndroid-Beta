package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
public final class gwa extends b14 {
    public boolean g0;
    public int h0;
    public int i0;
    public ValueAnimator j0;
    public final bxa k0;

    public gwa(bxa bxaVar, Context context, nwa nwaVar, krd krdVar) {
        super(context, nwaVar, null, 1, true, krdVar);
        this.k0 = bxaVar;
    }

    @Override
    public final void c() {
        this.k0.P0();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.g0) {
            o04 editText = this.k0.m1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.i0 - editText.getScrollY()) + (this.h0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new fga(editText, (byte) 10));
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
    public final void g() {
        super.g();
        j94 emojiView = getEmojiView();
        bxa bxaVar = this.k0;
        if (emojiView != null) {
            emojiView.A0 = false;
            emojiView.z2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(bxaVar.A2.d);
        }
        FrameLayout frameLayout = bxaVar.W1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        fwa fwaVar = bxaVar.l1;
        if (fwaVar != null) {
            fwaVar.bringToFront();
        }
        fwa fwaVar2 = bxaVar.o1;
        if (fwaVar2 != null) {
            fwaVar2.bringToFront();
        }
    }

    @Override
    public final void t(int i, int i2) {
        bxa bxaVar = this.k0;
        fwa fwaVar = bxaVar.l1;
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
        bxaVar.p2 = fwaVar.getTop() + bxaVar.o2;
        fwaVar.invalidate();
    }
}
