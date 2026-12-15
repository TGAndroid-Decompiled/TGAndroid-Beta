package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ae5 extends lx3 {
    public final uf5 d0;

    public ae5(uf5 uf5Var, LaunchActivity launchActivity, bf5 bf5Var, e eVar, yxb yxbVar) {
        super(launchActivity, bf5Var, eVar, 5, true, yxbVar);
        this.d0 = uf5Var;
    }

    @Override
    public final void C() {
        this.d0.b.requestApplyInsets();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == getEditText()) {
            canvas.save();
            uf5 uf5Var = this.d0;
            uf5Var.w1.getEditText().setTranslationY(view.getMeasuredHeight() - uf5Var.m5.f);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void g() {
        super.g();
        o54 emojiView = getEmojiView();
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
        qb4 qb4Var = this.d0.m5;
        if (qb4Var.f == 0.0f) {
            qb4Var.c(getMeasuredHeight());
        } else {
            qb4Var.a(getMeasuredHeight());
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
        vdd vddVar = this.d0.s3;
        if (i > 0) {
            vddVar.g(i);
        } else {
            vddVar.i(false);
        }
    }
}
