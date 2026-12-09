package defpackage;

import android.graphics.Canvas;
public final class jc extends hc {
    public int n;
    public boolean r;

    @Override
    public final void G(Canvas canvas, l4d l4dVar) {
        d(l4dVar);
        int b = l4dVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, l4dVar);
    }
}
