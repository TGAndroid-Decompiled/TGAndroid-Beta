package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ib5 extends nw3 {
    public final dd5 d0;

    public ib5(dd5 dd5Var, LaunchActivity launchActivity, jc5 jc5Var, e eVar, rtb rtbVar) {
        super(launchActivity, jc5Var, eVar, 5, true, rtbVar);
        this.d0 = dd5Var;
    }

    @Override
    public final void C() {
        this.d0.b.requestApplyInsets();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == getEditText()) {
            canvas.save();
            dd5 dd5Var = this.d0;
            dd5Var.w1.getEditText().setTranslationY(view.getMeasuredHeight() - dd5Var.m5.f);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void g() {
        super.g();
        r44 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.d0.b.getPaddingBottom());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ta4 ta4Var = this.d0.m5;
        if (ta4Var.f == 0.0f) {
            ta4Var.c(getMeasuredHeight());
        } else {
            ta4Var.a(getMeasuredHeight());
        }
    }

    @Override
    public final void r() {
        int i;
        if (this.e) {
            i = Math.max(0, getEmojiPadding());
        } else if (this.N) {
            i = Math.max(0, getKeyboardHeight());
        } else {
            i = 0;
        }
        n9d n9dVar = this.d0.s3;
        if (i > 0) {
            n9dVar.g(i);
        } else {
            n9dVar.i(false);
        }
    }
}
