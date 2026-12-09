package defpackage;

import android.graphics.Canvas;
public final class mc extends hc {
    public int n;
    public int r;
    public boolean s;

    @Override
    public final void G(Canvas canvas, l4d l4dVar) {
        d(l4dVar);
        int e = l4dVar.e();
        if (!this.s || this.n != l4dVar.j || this.r != e) {
            this.s = true;
            int i = l4dVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, l4dVar);
    }
}
