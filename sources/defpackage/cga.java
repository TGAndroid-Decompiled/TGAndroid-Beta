package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
public final class cga extends su3 {
    public boolean W;
    public int a0;
    public int b0;
    public ValueAnimator c0;
    public final xga d0;

    public cga(xga xgaVar, Context context, jga jgaVar, kqb kqbVar) {
        super(context, jgaVar, null, 1, true, kqbVar);
        this.d0 = xgaVar;
    }

    @Override
    public final void c(float f) {
        this.d0.U0();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.W) {
            hu3 editText = this.d0.n1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.b0 - editText.getScrollY()) + (this.a0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new k69(editText, (byte) 26));
            ValueAnimator valueAnimator = this.c0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.c0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(t43.f);
            ofFloat.start();
            this.W = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void f() {
        super.f();
        x24 emojiView = getEmojiView();
        xga xgaVar = this.d0;
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(xgaVar.B2.d);
        }
        FrameLayout frameLayout = xgaVar.X1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        bga bgaVar = xgaVar.m1;
        if (bgaVar != null) {
            bgaVar.bringToFront();
        }
        bga bgaVar2 = xgaVar.p1;
        if (bgaVar2 != null) {
            bgaVar2.bringToFront();
        }
    }

    @Override
    public final void q(int i, int i2) {
        xga xgaVar = this.d0;
        bga bgaVar = xgaVar.m1;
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
        xgaVar.q2 = bgaVar.getTop() + xgaVar.p2;
        bgaVar.invalidate();
    }
}
