package defpackage;

import android.graphics.Canvas;
public final class od extends jd {
    public int n;
    public int r;
    public boolean s;

    @Override
    public final void u0(Canvas canvas, fjd fjdVar) {
        d(fjdVar);
        int e = fjdVar.e();
        if (!this.s || this.n != fjdVar.j || this.r != e) {
            this.s = true;
            int i = fjdVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, fjdVar);
    }
}
