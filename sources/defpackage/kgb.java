package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class kgb extends on7 {
    private final Path O;
    public final ohb P;

    public kgb(ohb ohbVar, Activity activity, w73 w73Var, qm0 qm0Var) {
        super(activity, w73Var, qm0Var);
        this.P = ohbVar;
        this.O = new Path();
    }

    @Override
    public final void a(um0 um0Var, Canvas canvas, RectF rectF, float f) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.O.rewind();
        this.O.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.O);
        canvas.translate(0.0f, 0.0f);
        um0Var.b(canvas, true);
        canvas.restore();
    }
}
