package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class jb5 extends nw3 {
    public final ed5 d0;

    public jb5(ed5 ed5Var, LaunchActivity launchActivity, kc5 kc5Var, e eVar, stb stbVar) {
        super(launchActivity, kc5Var, eVar, 5, true, stbVar);
        this.d0 = ed5Var;
    }

    @Override
    public final void C() {
        this.d0.b.requestApplyInsets();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == getEditText()) {
            canvas.save();
            ed5 ed5Var = this.d0;
            ed5Var.w1.getEditText().setTranslationY(view.getMeasuredHeight() - ed5Var.m5.f);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void g() {
        super.g();
        r44 emojiView = getEmojiView();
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
        ua4 ua4Var = this.d0.m5;
        if (ua4Var.f == 0.0f) {
            ua4Var.c(getMeasuredHeight());
        } else {
            ua4Var.a(getMeasuredHeight());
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
        o9d o9dVar = this.d0.s3;
        if (i > 0) {
            o9dVar.g(i);
        } else {
            o9dVar.i(false);
        }
    }
}
