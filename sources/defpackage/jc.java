package defpackage;

import android.graphics.Canvas;
public final class jc extends hc {
    public int n;
    public boolean r;

    @Override
    public final void D0(Canvas canvas, p9d p9dVar) {
        d(p9dVar);
        int b = p9dVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, p9dVar);
    }
}
