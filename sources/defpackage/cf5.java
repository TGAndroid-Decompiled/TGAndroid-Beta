package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class cf5 extends zx3 {
    public final mg5 g0;

    public cf5(mg5 mg5Var, LaunchActivity launchActivity, vf5 vf5Var, e eVar, wie wieVar) {
        super(launchActivity, vf5Var, eVar, 5, true, wieVar);
        this.g0 = mg5Var;
    }

    @Override
    public final void C() {
        this.g0.b.requestApplyInsets();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == getEditText()) {
            canvas.save();
            mg5 mg5Var = this.g0;
            mg5Var.z1.getEditText().setTranslationY(view.getMeasuredHeight() - mg5Var.p5.f);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void g() {
        super.g();
        t54 emojiView = getEmojiView();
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
        lc4 lc4Var = this.g0.p5;
        if (lc4Var.f == 0.0f) {
            lc4Var.c(getMeasuredHeight());
        } else {
            lc4Var.a(getMeasuredHeight());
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
        o0g o0gVar = this.g0.v3;
        if (i > 0) {
            o0gVar.g(i);
        } else {
            o0gVar.i(false);
        }
    }
}
