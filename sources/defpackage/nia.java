package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
public final class nia extends uv3 {
    public boolean d0;
    public int e0;
    public int f0;
    public ValueAnimator g0;
    public final ija h0;

    public nia(ija ijaVar, Context context, uia uiaVar, ysb ysbVar) {
        super(context, uiaVar, null, 1, true, ysbVar);
        this.h0 = ijaVar;
    }

    @Override
    public final void c() {
        this.h0.O0();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.d0) {
            gv3 editText = this.h0.j1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.f0 - editText.getScrollY()) + (this.e0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new mia(editText, (byte) 0));
            ValueAnimator valueAnimator = this.g0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.g0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(q53.f);
            ofFloat.start();
            this.d0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void g() {
        super.g();
        x34 emojiView = getEmojiView();
        ija ijaVar = this.h0;
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(ijaVar.x2.d);
        }
        FrameLayout frameLayout = ijaVar.T1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        lia liaVar = ijaVar.i1;
        if (liaVar != null) {
            liaVar.bringToFront();
        }
        lia liaVar2 = ijaVar.l1;
        if (liaVar2 != null) {
            liaVar2.bringToFront();
        }
    }

    @Override
    public final void t(int i, int i2) {
        ija ijaVar = this.h0;
        lia liaVar = ijaVar.i1;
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
        ijaVar.m2 = liaVar.getTop() + ijaVar.l2;
        liaVar.invalidate();
    }
}
