package defpackage;

import android.graphics.Canvas;
public final class jd extends hd {
    public int n;
    public boolean r;

    @Override
    public final void o0(Canvas canvas, l4g l4gVar) {
        d(l4gVar);
        int b = l4gVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, l4gVar);
    }
}
