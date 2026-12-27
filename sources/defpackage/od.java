package defpackage;

import android.graphics.Canvas;
public final class od extends jd {
    public int n;
    public int r;
    public boolean s;

    @Override
    public final void j0(Canvas canvas, m2f m2fVar) {
        d(m2fVar);
        int e = m2fVar.e();
        if (!this.s || this.n != m2fVar.j || this.r != e) {
            this.s = true;
            int i = m2fVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, m2fVar);
    }
}
