package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public final class pe5 extends a {
    public final rj2 I1;
    public final vf5 J1;

    public pe5(vf5 vf5Var, LaunchActivity launchActivity, rj2 rj2Var) {
        super(launchActivity, null);
        this.J1 = vf5Var;
        this.I1 = rj2Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (getAdditionalSubtitleTextView().getVisibility() == 0) {
            canvas.save();
            canvas.translate(getSubtitleTextView().getLeft(), getSubtitleTextView().getY() - bm.M(1.0f));
            rj2 rj2Var = this.I1;
            rj2Var.f = (int) (getAdditionalSubtitleTextView().getAlpha() * 255.0f);
            rj2Var.draw(canvas);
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
