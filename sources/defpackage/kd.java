package defpackage;

import android.graphics.Canvas;
public final class kd extends fd {
    public int n;
    public int r;
    public boolean s;

    @Override
    public final void a0(Canvas canvas, xsf xsfVar) {
        d(xsfVar);
        int e = xsfVar.e();
        if (!this.s || this.n != xsfVar.j || this.r != e) {
            this.s = true;
            int i = xsfVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, xsfVar);
    }
}
