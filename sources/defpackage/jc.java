package defpackage;

import android.graphics.Canvas;
public final class jc extends hc {
    public int n;
    public boolean r;

    @Override
    public final void v(Canvas canvas, qgd qgdVar) {
        d(qgdVar);
        int b = qgdVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, qgdVar);
    }
}
