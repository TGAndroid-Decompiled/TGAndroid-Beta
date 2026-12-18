package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;
public final class lc extends hc {
    public final yta n;
    public int r;

    public lc(String str) {
        super(str);
        this.n = new yta(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override
    public final void v(Canvas canvas, qgd qgdVar) {
        d(qgdVar);
        c("shaderGradient", this.n, qgdVar.h, qgdVar.c, b(qgdVar));
        int alpha = Color.alpha(qgdVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, qgdVar);
    }
}
