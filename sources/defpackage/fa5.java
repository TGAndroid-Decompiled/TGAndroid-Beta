package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public final class fa5 extends a {
    public final qh2 H1;
    public final lb5 I1;

    public fa5(lb5 lb5Var, LaunchActivity launchActivity, qh2 qh2Var) {
        super(launchActivity, null);
        this.I1 = lb5Var;
        this.H1 = qh2Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (getAdditionalSubtitleTextView().getVisibility() == 0) {
            canvas.save();
            canvas.translate(getSubtitleTextView().getLeft(), getSubtitleTextView().getY() - hl.M(1.0f));
            qh2 qh2Var = this.H1;
            qh2Var.f = (int) (getAdditionalSubtitleTextView().getAlpha() * 255.0f);
            qh2Var.draw(canvas);
            canvas.restore();
            invalidate();
        }
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.I1.b.invalidate();
        }
    }
}
