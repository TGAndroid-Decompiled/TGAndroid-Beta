package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class hub extends hx7 {
    private final Path R;
    public final lvb S;

    public hub(lvb lvbVar, Activity activity, ua3 ua3Var, po0 po0Var) {
        super(activity, ua3Var, po0Var);
        this.S = lvbVar;
        this.R = new Path();
    }

    @Override
    public final void a(to0 to0Var, Canvas canvas, RectF rectF, float f) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.R.rewind();
        this.R.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.R);
        canvas.translate(0.0f, 0.0f);
        to0Var.b(canvas, true);
        canvas.restore();
    }
}
