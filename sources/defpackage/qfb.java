package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class qfb extends ym7 {
    private final Path O;
    public final ugb P;

    public qfb(ugb ugbVar, Activity activity, d73 d73Var, em0 em0Var) {
        super(activity, d73Var, em0Var);
        this.P = ugbVar;
        this.O = new Path();
    }

    @Override
    public final void a(im0 im0Var, Canvas canvas, RectF rectF, float f) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.O.rewind();
        this.O.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.O);
        canvas.translate(0.0f, 0.0f);
        im0Var.b(canvas, true);
        canvas.restore();
    }
}
