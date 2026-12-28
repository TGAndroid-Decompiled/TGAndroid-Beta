package defpackage;

import android.graphics.Canvas;
public final class hd extends fd {
    public int n;
    public boolean r;

    @Override
    public final void a0(Canvas canvas, xsf xsfVar) {
        d(xsfVar);
        int b = xsfVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, xsfVar);
    }
}
