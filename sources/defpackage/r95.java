package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class r95 extends vu3 {
    public final lb5 W;

    public r95(lb5 lb5Var, LaunchActivity launchActivity, sa5 sa5Var, e eVar, trb trbVar) {
        super(launchActivity, sa5Var, eVar, 5, true, trbVar);
        this.W = lb5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == getEditText()) {
            canvas.save();
            lb5 lb5Var = this.W;
            lb5Var.A1.getEditText().setTranslationY(view.getMeasuredHeight() - lb5Var.q5.f);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void f() {
        super.f();
        a34 emojiView = getEmojiView();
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
        e94 e94Var = this.W.q5;
        if (e94Var.f == 0.0f) {
            e94Var.c(getMeasuredHeight());
        } else {
            e94Var.a(getMeasuredHeight());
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
        k7d k7dVar = this.W.w3;
        if (i > 0) {
            k7dVar.g(i);
        } else {
            k7dVar.i(false);
        }
    }

    @Override
    public final void y() {
        this.W.b.requestApplyInsets();
    }
}
