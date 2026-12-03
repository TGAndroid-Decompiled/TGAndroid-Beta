package defpackage;

import android.graphics.Canvas;
public final class gc extends ec {
    public int n;
    public boolean r;

    @Override
    public final void F(Canvas canvas, t1d t1dVar) {
        d(t1dVar);
        int b = t1dVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, t1dVar);
    }
}
