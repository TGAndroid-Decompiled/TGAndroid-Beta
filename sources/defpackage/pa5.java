package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class pa5 extends uv3 {
    public final jc5 d0;

    public pa5(jc5 jc5Var, LaunchActivity launchActivity, qb5 qb5Var, e eVar, ysb ysbVar) {
        super(launchActivity, qb5Var, eVar, 5, true, ysbVar);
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
        x34 emojiView = getEmojiView();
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
        aa4 aa4Var = this.d0.m5;
        if (aa4Var.f == 0.0f) {
            aa4Var.c(getMeasuredHeight());
        } else {
            aa4Var.a(getMeasuredHeight());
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
        o8d o8dVar = this.d0.s3;
        if (i > 0) {
            o8dVar.g(i);
        } else {
            o8dVar.i(false);
        }
    }
}
