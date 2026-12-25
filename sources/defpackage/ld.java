package defpackage;

import android.graphics.Canvas;
public final class ld extends jd {
    public int n;
    public boolean r;

    @Override
    public final void t0(Canvas canvas, vhd vhdVar) {
        d(vhdVar);
        int b = vhdVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, vhdVar);
    }
}
