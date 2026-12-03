package defpackage;

import android.graphics.Canvas;
public final class ic extends ec {
    public int n;
    public int r;
    public boolean s;

    @Override
    public final void F(Canvas canvas, s1d s1dVar) {
        c(s1dVar);
        int e = s1dVar.e();
        if (!this.s || this.n != s1dVar.j || this.r != e) {
            this.s = true;
            int i = s1dVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, s1dVar);
    }
}
