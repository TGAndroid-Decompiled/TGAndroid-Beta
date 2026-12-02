package defpackage;

import android.graphics.Canvas;
public final class ic extends ec {
    public int n;
    public int r;
    public boolean s;

    @Override
    public final void F(Canvas canvas, t1d t1dVar) {
        c(t1dVar);
        int e = t1dVar.e();
        if (!this.s || this.n != t1dVar.j || this.r != e) {
            this.s = true;
            int i = t1dVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, t1dVar);
    }
}
