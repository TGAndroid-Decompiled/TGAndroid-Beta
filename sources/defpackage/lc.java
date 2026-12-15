package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;
public final class lc extends hc {
    public final yla n;
    public int r;

    public lc(String str) {
        super(str);
        this.n = new yla(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override
    public final void H(Canvas canvas, g6d g6dVar) {
        d(g6dVar);
        c("shaderGradient", this.n, g6dVar.h, g6dVar.c, b(g6dVar));
        int alpha = Color.alpha(g6dVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, g6dVar);
    }
}
