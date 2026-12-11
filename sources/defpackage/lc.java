package defpackage;

import android.graphics.Canvas;
public final class lc extends gc {
    public int n;
    public int r;
    public boolean s;

    @Override
    public final void E(Canvas canvas, b4d b4dVar) {
        d(b4dVar);
        int e = b4dVar.e();
        if (!this.s || this.n != b4dVar.j || this.r != e) {
            this.s = true;
            int i = b4dVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, b4dVar);
    }
}
