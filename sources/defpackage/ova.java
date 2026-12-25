package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
public final class ova extends e14 {
    public boolean g0;
    public int h0;
    public int i0;
    public ValueAnimator j0;
    public final jwa k0;

    public ova(jwa jwaVar, Context context, vva vvaVar, z6c z6cVar) {
        super(context, vvaVar, null, 1, true, z6cVar);
        this.k0 = jwaVar;
    }

    @Override
    public final void c() {
        this.k0.P0();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.g0) {
            r04 editText = this.k0.m1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.i0 - editText.getScrollY()) + (this.h0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new nfa(editText, (byte) 10));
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
    public final void g() {
        super.g();
        n94 emojiView = getEmojiView();
        jwa jwaVar = this.k0;
        if (emojiView != null) {
            emojiView.A0 = false;
            emojiView.z2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(jwaVar.A2.d);
        }
        FrameLayout frameLayout = jwaVar.W1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        nva nvaVar = jwaVar.l1;
        if (nvaVar != null) {
            nvaVar.bringToFront();
        }
        nva nvaVar2 = jwaVar.o1;
        if (nvaVar2 != null) {
            nvaVar2.bringToFront();
        }
    }

    @Override
    public final void t(int i, int i2) {
        jwa jwaVar = this.k0;
        nva nvaVar = jwaVar.l1;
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
        jwaVar.p2 = nvaVar.getTop() + jwaVar.o2;
        nvaVar.invalidate();
    }
}
