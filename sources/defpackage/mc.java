package defpackage;

import android.graphics.Canvas;
public final class mc extends hc {
    public int n;
    public int r;
    public boolean s;

    @Override
    public final void H(Canvas canvas, i6d i6dVar) {
        d(i6dVar);
        int e = i6dVar.e();
        if (!this.s || this.n != i6dVar.j || this.r != e) {
            this.s = true;
            int i = i6dVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, i6dVar);
    }
}
