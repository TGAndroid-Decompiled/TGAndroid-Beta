package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class kdb extends dn7 {
    private final Path R;
    public final neb S;

    public kdb(neb nebVar, Activity activity, j63 j63Var, nn0 nn0Var) {
        super(activity, j63Var, nn0Var);
        this.S = nebVar;
        this.R = new Path();
    }

    @Override
    public final void a(rn0 rn0Var, Canvas canvas, RectF rectF, float f) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.R.rewind();
        this.R.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.R);
        canvas.translate(0.0f, 0.0f);
        rn0Var.b(canvas, true);
        canvas.restore();
    }
}
