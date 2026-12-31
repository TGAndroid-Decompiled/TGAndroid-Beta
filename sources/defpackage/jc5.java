package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class jc5 extends jw3 {
    public final rd5 g0;

    public jc5(rd5 rd5Var, LaunchActivity launchActivity, ad5 ad5Var, e eVar, wue wueVar) {
        super(launchActivity, ad5Var, eVar, 5, true, wueVar);
        this.g0 = rd5Var;
    }

    @Override
    public final void C() {
        this.g0.b.requestApplyInsets();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == getEditText()) {
            canvas.save();
            rd5 rd5Var = this.g0;
            rd5Var.z1.getEditText().setTranslationY(view.getMeasuredHeight() - rd5Var.p5.f);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void g() {
        super.g();
        w34 emojiView = getEmojiView();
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
        la4 la4Var = this.g0.p5;
        if (la4Var.f == 0.0f) {
            la4Var.c(getMeasuredHeight());
        } else {
            la4Var.a(getMeasuredHeight());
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
        ybg ybgVar = this.g0.v3;
        if (i > 0) {
            ybgVar.g(i);
        } else {
            ybgVar.i(false);
        }
    }
}
