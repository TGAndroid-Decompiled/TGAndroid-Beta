package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
public final class iga extends qv3 {
    public boolean W;
    public int a0;
    public int b0;
    public ValueAnimator c0;
    public final dha d0;

    public iga(dha dhaVar, Context context, pga pgaVar, wqb wqbVar) {
        super(context, pgaVar, null, 1, true, wqbVar);
        this.d0 = dhaVar;
    }

    @Override
    public final void c(float f) {
        this.d0.U0();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.W) {
            gv3 editText = this.d0.n1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.b0 - editText.getScrollY()) + (this.a0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new o69(editText, (byte) 28));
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
    public final void f() {
        super.f();
        t34 emojiView = getEmojiView();
        dha dhaVar = this.d0;
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(dhaVar.B2.d);
        }
        FrameLayout frameLayout = dhaVar.X1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        hga hgaVar = dhaVar.m1;
        if (hgaVar != null) {
            hgaVar.bringToFront();
        }
        hga hgaVar2 = dhaVar.p1;
        if (hgaVar2 != null) {
            hgaVar2.bringToFront();
        }
    }

    @Override
    public final void q(int i, int i2) {
        dha dhaVar = this.d0;
        hga hgaVar = dhaVar.m1;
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
        dhaVar.q2 = hgaVar.getTop() + dhaVar.p2;
        hgaVar.invalidate();
    }
}
