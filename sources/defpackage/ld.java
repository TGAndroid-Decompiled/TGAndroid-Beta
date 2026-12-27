package defpackage;

import android.graphics.Canvas;
public final class ld extends jd {
    public int n;
    public boolean r;

    @Override
    public final void j0(Canvas canvas, m2f m2fVar) {
        d(m2fVar);
        int b = m2fVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, m2fVar);
    }
}
