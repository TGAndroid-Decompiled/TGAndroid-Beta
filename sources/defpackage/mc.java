package defpackage;

import android.graphics.Canvas;
public final class mc extends hc {
    public int n;
    public int r;
    public boolean s;

    @Override
    public final void H(Canvas canvas, u5d u5dVar) {
        d(u5dVar);
        int e = u5dVar.e();
        if (!this.s || this.n != u5dVar.j || this.r != e) {
            this.s = true;
            int i = u5dVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, u5dVar);
    }
}
