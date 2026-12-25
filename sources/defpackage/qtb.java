package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class qtb extends xw7 {
    private final Path R;
    public final uub S;

    public qtb(uub uubVar, Activity activity, ab3 ab3Var, so0 so0Var) {
        super(activity, ab3Var, so0Var);
        this.S = uubVar;
        this.R = new Path();
    }

    @Override
    public final void a(wo0 wo0Var, Canvas canvas, RectF rectF, float f) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.R.rewind();
        this.R.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.R);
        canvas.translate(0.0f, 0.0f);
        wo0Var.b(canvas, true);
        canvas.restore();
    }
}
