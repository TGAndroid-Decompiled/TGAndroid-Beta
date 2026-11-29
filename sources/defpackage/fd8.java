package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.PhotoViewer;
public final class fd8 implements f15, km0 {
    public final xm0 a;
    public final PhotoViewer b;

    public fd8(PhotoViewer photoViewer) {
        this.b = photoViewer;
        this.a = new xm0(photoViewer.c0, photoViewer.f0, 0, false);
    }

    @Override
    public final jm0 b() {
        jm0 jm0Var = new jm0(this, this, this);
        this.b.a0.add(jm0Var);
        return jm0Var;
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        this.b.P(canvas, this.a, -14277082, 855638016, false, true, true);
        canvas.drawColor(637534208);
        canvas.restore();
    }

    @Override
    public final void c(jm0 jm0Var) {
    }
}
