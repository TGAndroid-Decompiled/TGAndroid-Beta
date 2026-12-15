package defpackage;

import android.graphics.Canvas;
public final class jc extends hc {
    public int n;
    public boolean r;

    @Override
    public final void H(Canvas canvas, i6d i6dVar) {
        d(i6dVar);
        int b = i6dVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, i6dVar);
    }
}
