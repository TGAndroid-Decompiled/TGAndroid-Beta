package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
public final class b9a extends io0 {
    public final RectF m0;

    public b9a(c9a c9aVar) {
        super(c9aVar, c9aVar, c9aVar);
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
            zg9.c(canvas, rectF, 0.0f, this.c / 255.0f);
            canvas.restore();
        }
    }
}
