package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.PhotoViewer;
public final class mh8 implements l35, mm0 {
    public final an0 a;
    public final PhotoViewer b;

    public mh8(PhotoViewer photoViewer) {
        this.b = photoViewer;
        this.a = new an0(photoViewer.c0, photoViewer.f0, 0, false);
    }

    @Override
    public final void B(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        this.b.Q(canvas, this.a, -14277082, 855638016, false, true, true);
        canvas.drawColor(637534208);
        canvas.restore();
    }

    @Override
    public final lm0 b() {
        lm0 lm0Var = new lm0(this, this, this);
        this.b.a0.add(lm0Var);
        return lm0Var;
    }

    @Override
    public final void c(lm0 lm0Var) {
    }
}
