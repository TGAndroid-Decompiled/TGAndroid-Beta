package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
public final class gz9 extends in0 {
    public final RectF m0;

    public gz9(hz9 hz9Var) {
        super(hz9Var, hz9Var, hz9Var);
        this.m0 = new RectF();
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Rect rect = this.V.m;
        if (!rect.isEmpty() && this.c != 0) {
            RectF rectF = this.m0;
            rectF.set(rect);
            canvas.save();
            canvas.clipPath(m());
            u79.c(canvas, rectF, 0.0f, this.c / 255.0f);
            canvas.restore();
        }
    }
}
