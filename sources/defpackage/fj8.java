package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.PhotoViewer;
public final class fj8 implements u65, jn0 {
    public final xn0 a;
    public final PhotoViewer b;

    public fj8(PhotoViewer photoViewer) {
        this.b = photoViewer;
        this.a = new xn0(photoViewer.f0, photoViewer.i0, 0, false);
    }

    @Override
    public final in0 b() {
        in0 in0Var = new in0(this, this, this);
        this.b.d0.add(in0Var);
        return in0Var;
    }

    @Override
    public final void n(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        this.b.P(canvas, this.a, -14277082, 855638016, false, true, true);
        canvas.drawColor(637534208);
        canvas.restore();
    }

    @Override
    public final void c(in0 in0Var) {
    }
}
