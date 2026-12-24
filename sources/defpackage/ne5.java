package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ne5 extends nx3 {
    public final jg5 d0;

    public ne5(jg5 jg5Var, LaunchActivity launchActivity, pf5 pf5Var, e eVar, k0c k0cVar) {
        super(launchActivity, pf5Var, eVar, 5, true, k0cVar);
        this.d0 = jg5Var;
    }

    @Override
    public final void C() {
        this.d0.b.requestApplyInsets();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == getEditText()) {
            canvas.save();
            jg5 jg5Var = this.d0;
            jg5Var.w1.getEditText().setTranslationY(view.getMeasuredHeight() - jg5Var.m5.f);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void g() {
        super.g();
        n54 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.w2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.d0.b.getPaddingBottom());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ob4 ob4Var = this.d0.m5;
        if (ob4Var.f == 0.0f) {
            ob4Var.c(getMeasuredHeight());
        } else {
            ob4Var.a(getMeasuredHeight());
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
        jhd jhdVar = this.d0.s3;
        if (i > 0) {
            jhdVar.g(i);
        } else {
            jhdVar.i(false);
        }
    }
}
