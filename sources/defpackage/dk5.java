package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class dk5 extends g14 {
    public final yl5 g0;

    public dk5(yl5 yl5Var, LaunchActivity launchActivity, fl5 fl5Var, e eVar, h8c h8cVar) {
        super(launchActivity, fl5Var, eVar, 5, true, h8cVar);
        this.g0 = yl5Var;
    }

    @Override
    public final void C() {
        this.g0.b.requestApplyInsets();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == getEditText()) {
            canvas.save();
            yl5 yl5Var = this.g0;
            yl5Var.z1.getEditText().setTranslationY(view.getMeasuredHeight() - yl5Var.p5.f);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void g() {
        super.g();
        p94 emojiView = getEmojiView();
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
        ig4 ig4Var = this.g0.p5;
        if (ig4Var.f == 0.0f) {
            ig4Var.c(getMeasuredHeight());
        } else {
            ig4Var.a(getMeasuredHeight());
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
        zqd zqdVar = this.g0.v3;
        if (i > 0) {
            zqdVar.g(i);
        } else {
            zqdVar.i(false);
        }
    }
}
