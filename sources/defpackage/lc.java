package defpackage;

import android.graphics.Canvas;
public final class lc extends gc {
    public int n;
    public int r;
    public boolean s;

    @Override
    public final void B(Canvas canvas, q3d q3dVar) {
        d(q3dVar);
        int e = q3dVar.e();
        if (!this.s || this.n != q3dVar.j || this.r != e) {
            this.s = true;
            int i = q3dVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, q3dVar);
    }
}
