package defpackage;

import android.graphics.Canvas;
public final class gc extends ec {
    public int n;
    public boolean r;

    @Override
    public final void F(Canvas canvas, s1d s1dVar) {
        c(s1dVar);
        int b = s1dVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, s1dVar);
    }
}
