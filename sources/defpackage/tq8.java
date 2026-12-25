package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.PhotoViewer;
public final class tq8 implements ab5, io0 {
    public final wo0 a;
    public final PhotoViewer b;

    public tq8(PhotoViewer photoViewer) {
        this.b = photoViewer;
        this.a = new wo0(photoViewer.f0, photoViewer.i0, 0, false);
    }

    @Override
    public final ho0 b() {
        ho0 ho0Var = new ho0(this, this, this);
        this.b.d0.add(ho0Var);
        return ho0Var;
    }

    @Override
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        this.b.Q(canvas, this.a, -14277082, 855638016, false, true, true);
        canvas.drawColor(637534208);
        canvas.restore();
    }

    @Override
    public final void c(ho0 ho0Var) {
    }
}
