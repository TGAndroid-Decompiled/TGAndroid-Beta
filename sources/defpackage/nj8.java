package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.PhotoViewer;
public final class nj8 implements e55, sm0 {
    public final gn0 a;
    public final PhotoViewer b;

    public nj8(PhotoViewer photoViewer) {
        this.b = photoViewer;
        this.a = new gn0(photoViewer.c0, photoViewer.f0, 0, false);
    }

    @Override
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        this.b.Q(canvas, this.a, -14277082, 855638016, false, true, true);
        canvas.drawColor(637534208);
        canvas.restore();
    }

    @Override
    public final rm0 b() {
        rm0 rm0Var = new rm0(this, this, this);
        this.b.a0.add(rm0Var);
        return rm0Var;
    }

    @Override
    public final void c(rm0 rm0Var) {
    }
}
