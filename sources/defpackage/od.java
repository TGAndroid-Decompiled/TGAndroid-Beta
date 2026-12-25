package defpackage;

import android.graphics.Canvas;
public final class od extends jd {
    public int n;
    public int r;
    public boolean s;

    @Override
    public final void t0(Canvas canvas, vhd vhdVar) {
        d(vhdVar);
        int e = vhdVar.e();
        if (!this.s || this.n != vhdVar.j || this.r != e) {
            this.s = true;
            int i = vhdVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, vhdVar);
    }
}
