package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
public final class sna extends ay3 {
    public boolean g0;
    public int h0;
    public int i0;
    public ValueAnimator j0;
    public final noa k0;

    public sna(noa noaVar, Context context, zna znaVar, ule uleVar) {
        super(context, znaVar, null, 1, true, uleVar);
        this.k0 = noaVar;
    }

    @Override
    public final void c() {
        this.k0.P0();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.g0) {
            ox3 editText = this.k0.m1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.i0 - editText.getScrollY()) + (this.h0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new f8a(editText, (byte) 10));
            ValueAnimator valueAnimator = this.j0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.j0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(i63.f);
            ofFloat.start();
            this.g0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void g() {
        super.g();
        u54 emojiView = getEmojiView();
        noa noaVar = this.k0;
        if (emojiView != null) {
            emojiView.A0 = false;
            emojiView.z2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(noaVar.A2.d);
        }
        FrameLayout frameLayout = noaVar.W1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        rna rnaVar = noaVar.l1;
        if (rnaVar != null) {
            rnaVar.bringToFront();
        }
        rna rnaVar2 = noaVar.o1;
        if (rnaVar2 != null) {
            rnaVar2.bringToFront();
        }
    }

    @Override
    public final void t(int i, int i2) {
        noa noaVar = this.k0;
        rna rnaVar = noaVar.l1;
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
        noaVar.p2 = rnaVar.getTop() + noaVar.o2;
        rnaVar.invalidate();
    }
}
