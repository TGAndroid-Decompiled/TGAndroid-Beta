package defpackage;

import android.graphics.Canvas;
public final class mc extends hc {
    public int n;
    public int r;
    public boolean s;

    @Override
    public final void H(Canvas canvas, g6d g6dVar) {
        d(g6dVar);
        int e = g6dVar.e();
        if (!this.s || this.n != g6dVar.j || this.r != e) {
            this.s = true;
            int i = g6dVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, g6dVar);
    }
}
