package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
public final class vka extends tw3 {
    public boolean d0;
    public int e0;
    public int f0;
    public ValueAnimator g0;
    public final qla h0;

    public vka(qla qlaVar, Context context, cla claVar, nvb nvbVar) {
        super(context, claVar, null, 1, true, nvbVar);
        this.h0 = qlaVar;
    }

    @Override
    public final void c() {
        this.h0.O0();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.d0) {
            fw3 editText = this.h0.j1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.f0 - editText.getScrollY()) + (this.e0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new dba(editText, (byte) 4));
            ValueAnimator valueAnimator = this.g0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.g0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(n63.f);
            ofFloat.start();
            this.d0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void g() {
        super.g();
        w44 emojiView = getEmojiView();
        qla qlaVar = this.h0;
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(qlaVar.x2.d);
        }
        FrameLayout frameLayout = qlaVar.T1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        uka ukaVar = qlaVar.i1;
        if (ukaVar != null) {
            ukaVar.bringToFront();
        }
        uka ukaVar2 = qlaVar.l1;
        if (ukaVar2 != null) {
            ukaVar2.bringToFront();
        }
    }

    @Override
    public final void t(int i, int i2) {
        qla qlaVar = this.h0;
        uka ukaVar = qlaVar.i1;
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
        qlaVar.m2 = ukaVar.getTop() + qlaVar.l2;
        ukaVar.invalidate();
    }
}
