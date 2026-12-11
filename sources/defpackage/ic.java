package defpackage;

import android.graphics.Canvas;
public final class ic extends gc {
    public int n;
    public boolean r;

    @Override
    public final void E(Canvas canvas, b4d b4dVar) {
        d(b4dVar);
        int b = b4dVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, b4dVar);
    }
}
