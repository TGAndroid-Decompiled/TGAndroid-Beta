package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public final class rk5 extends a {
    public final xl2 L1;
    public final yl5 M1;

    public rk5(yl5 yl5Var, LaunchActivity launchActivity, xl2 xl2Var) {
        super(launchActivity, null);
        this.M1 = yl5Var;
        this.L1 = xl2Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (getAdditionalSubtitleTextView().getVisibility() == 0) {
            canvas.save();
            canvas.translate(getSubtitleTextView().getLeft(), getSubtitleTextView().getY() - cn.M(1.0f));
            xl2 xl2Var = this.L1;
            xl2Var.f = (int) (getAdditionalSubtitleTextView().getAlpha() * 255.0f);
            xl2Var.draw(canvas);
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
