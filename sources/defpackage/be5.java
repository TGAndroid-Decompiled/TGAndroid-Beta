package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class be5 extends mx3 {
    public final vf5 d0;

    public be5(vf5 vf5Var, LaunchActivity launchActivity, cf5 cf5Var, e eVar, ayb aybVar) {
        super(launchActivity, cf5Var, eVar, 5, true, aybVar);
        this.d0 = vf5Var;
    }

    @Override
    public final void C() {
        this.d0.b.requestApplyInsets();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == getEditText()) {
            canvas.save();
            vf5 vf5Var = this.d0;
            vf5Var.w1.getEditText().setTranslationY(view.getMeasuredHeight() - vf5Var.m5.f);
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
        xdd xddVar = this.d0.s3;
        if (i > 0) {
            xddVar.g(i);
        } else {
            xddVar.i(false);
        }
    }
}
