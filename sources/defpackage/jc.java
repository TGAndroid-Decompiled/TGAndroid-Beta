package defpackage;

import android.graphics.Canvas;
public final class jc extends hc {
    public int n;
    public boolean r;

    @Override
    public final void H(Canvas canvas, u5d u5dVar) {
        d(u5dVar);
        int b = u5dVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, u5dVar);
    }
}
