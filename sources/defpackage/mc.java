package defpackage;

import android.graphics.Canvas;
public final class mc extends hc {
    public int n;
    public int r;
    public boolean s;

    @Override
    public final void H(Canvas canvas, e6d e6dVar) {
        d(e6dVar);
        int e = e6dVar.e();
        if (!this.s || this.n != e6dVar.j || this.r != e) {
            this.s = true;
            int i = e6dVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, e6dVar);
    }
}
