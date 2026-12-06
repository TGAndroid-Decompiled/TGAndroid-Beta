package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public final class mc5 extends a {
    public final bj2 I1;
    public final td5 J1;

    public mc5(td5 td5Var, LaunchActivity launchActivity, bj2 bj2Var) {
        super(launchActivity, null);
        this.J1 = td5Var;
        this.I1 = bj2Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (getAdditionalSubtitleTextView().getVisibility() == 0) {
            canvas.save();
            canvas.translate(getSubtitleTextView().getLeft(), getSubtitleTextView().getY() - ul.M(1.0f));
            bj2 bj2Var = this.I1;
            bj2Var.f = (int) (getAdditionalSubtitleTextView().getAlpha() * 255.0f);
            bj2Var.draw(canvas);
            canvas.restore();
            invalidate();
        }
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.J1.b.invalidate();
        }
    }
}
