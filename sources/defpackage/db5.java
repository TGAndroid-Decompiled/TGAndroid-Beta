package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public final class db5 extends a {
    public final ji2 I1;
    public final jc5 J1;

    public db5(jc5 jc5Var, LaunchActivity launchActivity, ji2 ji2Var) {
        super(launchActivity, null);
        this.J1 = jc5Var;
        this.I1 = ji2Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (getAdditionalSubtitleTextView().getVisibility() == 0) {
            canvas.save();
            canvas.translate(getSubtitleTextView().getLeft(), getSubtitleTextView().getY() - gl.M(1.0f));
            ji2 ji2Var = this.I1;
            ji2Var.f = (int) (getAdditionalSubtitleTextView().getAlpha() * 255.0f);
            ji2Var.draw(canvas);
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
