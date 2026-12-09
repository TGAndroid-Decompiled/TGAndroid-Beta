package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class dd5 extends xw3 {
    public final xe5 d0;

    public dd5(xe5 xe5Var, LaunchActivity launchActivity, ee5 ee5Var, e eVar, iwb iwbVar) {
        super(launchActivity, ee5Var, eVar, 5, true, iwbVar);
        this.d0 = xe5Var;
    }

    @Override
    public final void C() {
        this.d0.b.requestApplyInsets();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == getEditText()) {
            canvas.save();
            xe5 xe5Var = this.d0;
            xe5Var.w1.getEditText().setTranslationY(view.getMeasuredHeight() - xe5Var.m5.f);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void g() {
        super.g();
        a54 emojiView = getEmojiView();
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
        bb4 bb4Var = this.d0.m5;
        if (bb4Var.f == 0.0f) {
            bb4Var.c(getMeasuredHeight());
        } else {
            bb4Var.a(getMeasuredHeight());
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
        bcd bcdVar = this.d0.s3;
        if (i > 0) {
            bcdVar.g(i);
        } else {
            bcdVar.i(false);
        }
    }
}
