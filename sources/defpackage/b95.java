package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public final class b95 extends a {
    public final ph2 H1;
    public final ha5 I1;

    public b95(ha5 ha5Var, LaunchActivity launchActivity, ph2 ph2Var) {
        super(launchActivity, null);
        this.I1 = ha5Var;
        this.H1 = ph2Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (getAdditionalSubtitleTextView().getVisibility() == 0) {
            canvas.save();
            canvas.translate(getSubtitleTextView().getLeft(), getSubtitleTextView().getY() - gl.M(1.0f));
            ph2 ph2Var = this.H1;
            ph2Var.f = (int) (getAdditionalSubtitleTextView().getAlpha() * 255.0f);
            ph2Var.draw(canvas);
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
