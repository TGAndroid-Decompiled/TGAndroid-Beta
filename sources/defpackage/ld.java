package defpackage;

import android.graphics.Canvas;
public final class ld extends jd {
    public int n;
    public boolean r;

    @Override
    public final void u0(Canvas canvas, fjd fjdVar) {
        d(fjdVar);
        int b = fjdVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, fjdVar);
    }
}
