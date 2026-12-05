package defpackage;

import android.graphics.Canvas;
public final class gc extends ec {
    public int n;
    public boolean r;

    @Override
    public final void D(Canvas canvas, j3d j3dVar) {
        d(j3dVar);
        int b = j3dVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, j3dVar);
    }
}
