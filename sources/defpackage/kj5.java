package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public final class kj5 extends a {
    public final uk2 L1;
    public final rk5 M1;

    public kj5(rk5 rk5Var, LaunchActivity launchActivity, uk2 uk2Var) {
        super(launchActivity, null);
        this.M1 = rk5Var;
        this.L1 = uk2Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (getAdditionalSubtitleTextView().getVisibility() == 0) {
            canvas.save();
            canvas.translate(getSubtitleTextView().getLeft(), getSubtitleTextView().getY() - cm.M(1.0f));
            uk2 uk2Var = this.L1;
            uk2Var.f = (int) (getAdditionalSubtitleTextView().getAlpha() * 255.0f);
            uk2Var.draw(canvas);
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
