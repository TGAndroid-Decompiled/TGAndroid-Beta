package defpackage;

import android.graphics.Canvas;
public final class ic extends gc {
    public int n;
    public boolean r;

    @Override
    public final void B(Canvas canvas, q3d q3dVar) {
        d(q3dVar);
        int b = q3dVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, q3dVar);
    }
}
