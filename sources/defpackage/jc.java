package defpackage;

import android.graphics.Canvas;
public final class jc extends ec {
    public int n;
    public int r;
    public boolean s;

    @Override
    public final void D(Canvas canvas, j3d j3dVar) {
        d(j3dVar);
        int e = j3dVar.e();
        if (!this.s || this.n != j3dVar.j || this.r != e) {
            this.s = true;
            int i = j3dVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, j3dVar);
    }
}
