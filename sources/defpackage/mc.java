package defpackage;

import android.graphics.Canvas;
public final class mc extends hc {
    public int n;
    public int r;
    public boolean s;

    @Override
    public final void v(Canvas canvas, qgd qgdVar) {
        d(qgdVar);
        int e = qgdVar.e();
        if (!this.s || this.n != qgdVar.j || this.r != e) {
            this.s = true;
            int i = qgdVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, qgdVar);
    }
}
