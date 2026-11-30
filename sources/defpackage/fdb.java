package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class fdb extends wk7 {
    private final Path O;
    public final jeb P;

    public fdb(jeb jebVar, Activity activity, g63 g63Var, tl0 tl0Var) {
        super(activity, g63Var, tl0Var);
        this.P = jebVar;
        this.O = new Path();
    }

    @Override
    public final void a(xl0 xl0Var, Canvas canvas, RectF rectF, float f) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.O.rewind();
        this.O.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.O);
        canvas.translate(0.0f, 0.0f);
        xl0Var.b(canvas, true);
        canvas.restore();
    }
}
