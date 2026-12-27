package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class uj5 extends b14 {
    public final pl5 g0;

    public uj5(pl5 pl5Var, LaunchActivity launchActivity, wk5 wk5Var, e eVar, krd krdVar) {
        super(launchActivity, wk5Var, eVar, 5, true, krdVar);
        this.g0 = pl5Var;
    }

    @Override
    public final void C() {
        this.g0.b.requestApplyInsets();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == getEditText()) {
            canvas.save();
            pl5 pl5Var = this.g0;
            pl5Var.z1.getEditText().setTranslationY(view.getMeasuredHeight() - pl5Var.p5.f);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void g() {
        super.g();
        j94 emojiView = getEmojiView();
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
        bg4 bg4Var = this.g0.p5;
        if (bg4Var.f == 0.0f) {
            bg4Var.c(getMeasuredHeight());
        } else {
            bg4Var.a(getMeasuredHeight());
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
        eaf eafVar = this.g0.v3;
        if (i > 0) {
            eafVar.g(i);
        } else {
            eafVar.i(false);
        }
    }
}
