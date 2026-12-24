package defpackage;

import android.graphics.Canvas;
public final class mc extends hc {
    public int n;
    public int r;
    public boolean s;

    @Override
    public final void D0(Canvas canvas, p9d p9dVar) {
        d(p9dVar);
        int e = p9dVar.e();
        if (!this.s || this.n != p9dVar.j || this.r != e) {
            this.s = true;
            int i = p9dVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, p9dVar);
    }
}
