package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class oa5 extends tv3 {
    public final jc5 d0;

    public oa5(jc5 jc5Var, LaunchActivity launchActivity, pb5 pb5Var, e eVar, vsb vsbVar) {
        super(launchActivity, pb5Var, eVar, 5, true, vsbVar);
        this.d0 = jc5Var;
    }

    @Override
    public final void C() {
        this.d0.b.requestApplyInsets();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == getEditText()) {
            canvas.save();
            jc5 jc5Var = this.d0;
            jc5Var.w1.getEditText().setTranslationY(view.getMeasuredHeight() - jc5Var.m5.f);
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
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.d0.b.getPaddingBottom());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        z94 z94Var = this.d0.m5;
        if (z94Var.f == 0.0f) {
            z94Var.c(getMeasuredHeight());
        } else {
            z94Var.a(getMeasuredHeight());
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
        l8d l8dVar = this.d0.s3;
        if (i > 0) {
            l8dVar.g(i);
        } else {
            l8dVar.i(false);
        }
    }
}
