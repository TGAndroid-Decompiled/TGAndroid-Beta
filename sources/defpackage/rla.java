package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
public final class rla extends xw3 {
    public boolean d0;
    public int e0;
    public int f0;
    public ValueAnimator g0;
    public final nma h0;

    public rla(nma nmaVar, Context context, yla ylaVar, iwb iwbVar) {
        super(context, ylaVar, null, 1, true, iwbVar);
        this.h0 = nmaVar;
    }

    @Override
    public final void c() {
        this.h0.O0();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.d0) {
            jw3 editText = this.h0.j1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.f0 - editText.getScrollY()) + (this.e0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new y8a(editText, (byte) 8));
            ValueAnimator valueAnimator = this.g0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.g0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(t63.f);
            ofFloat.start();
            this.d0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void g() {
        super.g();
        a54 emojiView = getEmojiView();
        nma nmaVar = this.h0;
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(nmaVar.x2.d);
        }
        FrameLayout frameLayout = nmaVar.T1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        qla qlaVar = nmaVar.i1;
        if (qlaVar != null) {
            qlaVar.bringToFront();
        }
        qla qlaVar2 = nmaVar.l1;
        if (qlaVar2 != null) {
            qlaVar2.bringToFront();
        }
    }

    @Override
    public final void t(int i, int i2) {
        nma nmaVar = this.h0;
        qla qlaVar = nmaVar.i1;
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
        nmaVar.m2 = qlaVar.getTop() + nmaVar.l2;
        qlaVar.invalidate();
    }
}
