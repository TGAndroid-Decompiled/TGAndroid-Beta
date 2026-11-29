package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class i95 extends qv3 {
    public final db5 W;

    public i95(db5 db5Var, LaunchActivity launchActivity, ja5 ja5Var, e eVar, wqb wqbVar) {
        super(launchActivity, ja5Var, eVar, 5, true, wqbVar);
        this.W = db5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == getEditText()) {
            canvas.save();
            db5 db5Var = this.W;
            db5Var.A1.getEditText().setTranslationY(view.getMeasuredHeight() - db5Var.q5.f);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void f() {
        super.f();
        t34 emojiView = getEmojiView();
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
        w94 w94Var = this.W.q5;
        if (w94Var.f == 0.0f) {
            w94Var.c(getMeasuredHeight());
        } else {
            w94Var.a(getMeasuredHeight());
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
        d6d d6dVar = this.W.w3;
        if (i > 0) {
            d6dVar.g(i);
        } else {
            d6dVar.i(false);
        }
    }

    @Override
    public final void y() {
        this.W.b.requestApplyInsets();
    }
}
