package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class n85 extends su3 {
    public final ha5 W;

    public n85(ha5 ha5Var, LaunchActivity launchActivity, o95 o95Var, e eVar, kqb kqbVar) {
        super(launchActivity, o95Var, eVar, 5, true, kqbVar);
        this.W = ha5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == getEditText()) {
            canvas.save();
            ha5 ha5Var = this.W;
            ha5Var.A1.getEditText().setTranslationY(view.getMeasuredHeight() - ha5Var.q5.f);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void f() {
        super.f();
        x24 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.W.b.getPaddingBottom());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        c94 c94Var = this.W.q5;
        if (c94Var.f == 0.0f) {
            c94Var.c(getMeasuredHeight());
        } else {
            c94Var.a(getMeasuredHeight());
        }
    }

    @Override
    public final void p() {
        int i;
        if (this.e) {
            i = Math.max(0, getEmojiPadding());
        } else if (this.O) {
            i = Math.max(0, getKeyboardHeight());
        } else {
            i = 0;
        }
        s5d s5dVar = this.W.w3;
        if (i > 0) {
            s5dVar.g(i);
        } else {
            s5dVar.i(false);
        }
    }

    @Override
    public final void y() {
        this.W.b.requestApplyInsets();
    }
}
