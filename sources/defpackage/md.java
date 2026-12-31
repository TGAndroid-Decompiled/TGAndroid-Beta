package defpackage;

import android.graphics.Canvas;
public final class md extends hd {
    public int n;
    public int r;
    public boolean s;

    @Override
    public final void o0(Canvas canvas, l4g l4gVar) {
        d(l4gVar);
        int e = l4gVar.e();
        if (!this.s || this.n != l4gVar.j || this.r != e) {
            this.s = true;
            int i = l4gVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, l4gVar);
    }
}
