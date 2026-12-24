package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.PhotoViewer;
public final class fl8 implements p55, rm0 {
    public final en0 a;
    public final PhotoViewer b;

    public fl8(PhotoViewer photoViewer) {
        this.b = photoViewer;
        this.a = new en0(photoViewer.c0, photoViewer.f0, 0, false);
    }

    @Override
    public final qm0 b() {
        qm0 qm0Var = new qm0(this, this, this);
        this.b.a0.add(qm0Var);
        return qm0Var;
    }

    @Override
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        this.b.Q(canvas, this.a, -14277082, 855638016, false, true, true);
        canvas.drawColor(637534208);
        canvas.restore();
    }

    @Override
    public final void c(qm0 qm0Var) {
    }
}
