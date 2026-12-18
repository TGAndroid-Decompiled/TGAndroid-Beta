package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.PhotoViewer;
public final class fq8 implements t95, in0 {
    public final xn0 a;
    public final PhotoViewer b;

    public fq8(PhotoViewer photoViewer) {
        this.b = photoViewer;
        this.a = new xn0(photoViewer.f0, photoViewer.i0, 0, false);
    }

    @Override
    public final hn0 b() {
        hn0 hn0Var = new hn0(this, this, this);
        this.b.d0.add(hn0Var);
        return hn0Var;
    }

    @Override
    public final void t(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        this.b.P(canvas, this.a, -14277082, 855638016, false, true, true);
        canvas.drawColor(637534208);
        canvas.restore();
    }

    @Override
    public final void c(hn0 hn0Var) {
    }
}
