package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public final class nk5 extends a {
    public final vl2 L1;
    public final ul5 M1;

    public nk5(ul5 ul5Var, LaunchActivity launchActivity, vl2 vl2Var) {
        super(launchActivity, null);
        this.M1 = ul5Var;
        this.L1 = vl2Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (getAdditionalSubtitleTextView().getVisibility() == 0) {
            canvas.save();
            canvas.translate(getSubtitleTextView().getLeft(), getSubtitleTextView().getY() - cn.M(1.0f));
            vl2 vl2Var = this.L1;
            vl2Var.f = (int) (getAdditionalSubtitleTextView().getAlpha() * 255.0f);
            vl2Var.draw(canvas);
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
