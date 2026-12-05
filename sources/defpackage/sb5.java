package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class sb5 extends pw3 {
    public final nd5 d0;

    public sb5(nd5 nd5Var, LaunchActivity launchActivity, tc5 tc5Var, e eVar, hvb hvbVar) {
        super(launchActivity, tc5Var, eVar, 5, true, hvbVar);
        this.d0 = nd5Var;
    }

    @Override
    public final void C() {
        this.d0.b.requestApplyInsets();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == getEditText()) {
            canvas.save();
            nd5 nd5Var = this.d0;
            nd5Var.w1.getEditText().setTranslationY(view.getMeasuredHeight() - nd5Var.m5.f);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void g() {
        super.g();
        s44 emojiView = getEmojiView();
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
        cbd cbdVar = this.d0.s3;
        if (i > 0) {
            cbdVar.g(i);
        } else {
            cbdVar.i(false);
        }
    }
}
