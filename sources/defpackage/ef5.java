package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ef5 extends ay3 {
    public final og5 g0;

    public ef5(og5 og5Var, LaunchActivity launchActivity, xf5 xf5Var, e eVar, ule uleVar) {
        super(launchActivity, xf5Var, eVar, 5, true, uleVar);
        this.g0 = og5Var;
    }

    @Override
    public final void C() {
        this.g0.b.requestApplyInsets();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == getEditText()) {
            canvas.save();
            og5 og5Var = this.g0;
            og5Var.z1.getEditText().setTranslationY(view.getMeasuredHeight() - og5Var.p5.f);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void g() {
        super.g();
        u54 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.A0 = false;
            emojiView.z2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.g0.b.getPaddingBottom());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        mc4 mc4Var = this.g0.p5;
        if (mc4Var.f == 0.0f) {
            mc4Var.c(getMeasuredHeight());
        } else {
            mc4Var.a(getMeasuredHeight());
        }
    }

    @Override
    public final void r() {
        int i;
        if (this.e) {
            i = Math.max(0, getEmojiPadding());
        } else if (this.Q) {
            i = Math.max(0, getKeyboardHeight());
        } else {
            i = 0;
        }
        j4g j4gVar = this.g0.v3;
        if (i > 0) {
            j4gVar.g(i);
        } else {
            j4gVar.i(false);
        }
    }
}
