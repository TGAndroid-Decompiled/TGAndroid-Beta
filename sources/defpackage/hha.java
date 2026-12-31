package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
public final class hha extends jw3 {
    public boolean g0;
    public int h0;
    public int i0;
    public ValueAnimator j0;
    public final bia k0;

    public hha(bia biaVar, Context context, oha ohaVar, wue wueVar) {
        super(context, ohaVar, null, 1, true, wueVar);
        this.k0 = biaVar;
    }

    @Override
    public final void c() {
        this.k0.P0();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.g0) {
            xv3 editText = this.k0.m1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.i0 - editText.getScrollY()) + (this.h0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new f2a(editText, (byte) 10));
            ValueAnimator valueAnimator = this.j0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.j0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(t43.f);
            ofFloat.start();
            this.g0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void g() {
        super.g();
        w34 emojiView = getEmojiView();
        bia biaVar = this.k0;
        if (emojiView != null) {
            emojiView.A0 = false;
            emojiView.z2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(biaVar.A2.d);
        }
        FrameLayout frameLayout = biaVar.W1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        gha ghaVar = biaVar.l1;
        if (ghaVar != null) {
            ghaVar.bringToFront();
        }
        gha ghaVar2 = biaVar.o1;
        if (ghaVar2 != null) {
            ghaVar2.bringToFront();
        }
    }

    @Override
    public final void t(int i, int i2) {
        bia biaVar = this.k0;
        gha ghaVar = biaVar.l1;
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
        biaVar.p2 = ghaVar.getTop() + biaVar.o2;
        ghaVar.invalidate();
    }
}
