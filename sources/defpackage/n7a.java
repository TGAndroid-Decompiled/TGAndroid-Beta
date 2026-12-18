package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
public final class n7a extends hn0 {
    public final RectF o0;

    public n7a(o7a o7aVar) {
        super(o7aVar, o7aVar, o7aVar);
        this.o0 = new RectF();
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Rect rect = this.W.m;
        if (!rect.isEmpty() && this.c != 0) {
            RectF rectF = this.o0;
            rectF.set(rect);
            canvas.save();
            canvas.clipPath(m());
            ff9.c(canvas, rectF, 0.0f, this.c / 255.0f);
            canvas.restore();
        }
    }
}
