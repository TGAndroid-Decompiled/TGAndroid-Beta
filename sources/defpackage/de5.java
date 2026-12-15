package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class de5 extends mx3 {
    public final xf5 d0;

    public de5(xf5 xf5Var, LaunchActivity launchActivity, ef5 ef5Var, e eVar, cyb cybVar) {
        super(launchActivity, ef5Var, eVar, 5, true, cybVar);
        this.d0 = xf5Var;
    }

    @Override
    public final void C() {
        this.d0.b.requestApplyInsets();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == getEditText()) {
            canvas.save();
            xf5 xf5Var = this.d0;
            xf5Var.w1.getEditText().setTranslationY(view.getMeasuredHeight() - xf5Var.m5.f);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void g() {
        super.g();
        p54 emojiView = getEmojiView();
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
        rb4 rb4Var = this.d0.m5;
        if (rb4Var.f == 0.0f) {
            rb4Var.c(getMeasuredHeight());
        } else {
            rb4Var.a(getMeasuredHeight());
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
        zdd zddVar = this.d0.s3;
        if (i > 0) {
            zddVar.g(i);
        } else {
            zddVar.i(false);
        }
    }
}
