package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public final class rd5 extends a {
    public final fj2 I1;
    public final xe5 J1;

    public rd5(xe5 xe5Var, LaunchActivity launchActivity, fj2 fj2Var) {
        super(launchActivity, null);
        this.J1 = xe5Var;
        this.I1 = fj2Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (getAdditionalSubtitleTextView().getVisibility() == 0) {
            canvas.save();
            canvas.translate(getSubtitleTextView().getLeft(), getSubtitleTextView().getY() - am.M(1.0f));
            fj2 fj2Var = this.I1;
            fj2Var.f = (int) (getAdditionalSubtitleTextView().getAlpha() * 255.0f);
            fj2Var.draw(canvas);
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
