package defpackage;

import android.graphics.Canvas;
public final class kd extends fd {
    public int n;
    public int r;
    public boolean s;

    @Override
    public final void Z(Canvas canvas, rwf rwfVar) {
        d(rwfVar);
        int e = rwfVar.e();
        if (!this.s || this.n != rwfVar.j || this.r != e) {
            this.s = true;
            int i = rwfVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, rwfVar);
    }
}
