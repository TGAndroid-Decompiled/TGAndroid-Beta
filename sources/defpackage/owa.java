package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
public final class owa extends g14 {
    public boolean g0;
    public int h0;
    public int i0;
    public ValueAnimator j0;
    public final jxa k0;

    public owa(jxa jxaVar, Context context, vwa vwaVar, h8c h8cVar) {
        super(context, vwaVar, null, 1, true, h8cVar);
        this.k0 = jxaVar;
    }

    @Override
    public final void c() {
        this.k0.P0();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.g0) {
            t04 editText = this.k0.m1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.i0 - editText.getScrollY()) + (this.h0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new mia(editText, (byte) 9));
            ValueAnimator valueAnimator = this.j0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.j0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(m93.f);
            ofFloat.start();
            this.g0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void g() {
        super.g();
        p94 emojiView = getEmojiView();
        jxa jxaVar = this.k0;
        if (emojiView != null) {
            emojiView.A0 = false;
            emojiView.z2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(jxaVar.A2.d);
        }
        FrameLayout frameLayout = jxaVar.W1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        nwa nwaVar = jxaVar.l1;
        if (nwaVar != null) {
            nwaVar.bringToFront();
        }
        nwa nwaVar2 = jxaVar.o1;
        if (nwaVar2 != null) {
            nwaVar2.bringToFront();
        }
    }

    @Override
    public final void t(int i, int i2) {
        jxa jxaVar = this.k0;
        nwa nwaVar = jxaVar.l1;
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
        jxaVar.p2 = nwaVar.getTop() + jxaVar.o2;
        nwaVar.invalidate();
    }
}
