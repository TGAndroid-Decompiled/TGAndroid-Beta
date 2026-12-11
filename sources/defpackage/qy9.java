package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
public final class qy9 extends rm0 {
    public final RectF l0;

    public qy9(ry9 ry9Var) {
        super(ry9Var, ry9Var, ry9Var);
        this.l0 = new RectF();
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Rect rect = this.T.m;
        if (!rect.isEmpty() && this.c != 0) {
            RectF rectF = this.l0;
            rectF.set(rect);
            canvas.save();
            canvas.clipPath(m());
            e79.c(canvas, rectF, 0.0f, this.c / 255.0f);
            canvas.restore();
        }
    }
}
