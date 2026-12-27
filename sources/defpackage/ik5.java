package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public final class ik5 extends a {
    public final ol2 L1;
    public final pl5 M1;

    public ik5(pl5 pl5Var, LaunchActivity launchActivity, ol2 ol2Var) {
        super(launchActivity, null);
        this.M1 = pl5Var;
        this.L1 = ol2Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (getAdditionalSubtitleTextView().getVisibility() == 0) {
            canvas.save();
            canvas.translate(getSubtitleTextView().getLeft(), getSubtitleTextView().getY() - an.M(1.0f));
            ol2 ol2Var = this.L1;
            ol2Var.f = (int) (getAdditionalSubtitleTextView().getAlpha() * 255.0f);
            ol2Var.draw(canvas);
            canvas.restore();
            invalidate();
        }
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.M1.b.invalidate();
        }
    }
}
