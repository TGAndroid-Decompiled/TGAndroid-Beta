package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;
public final class lc extends hc {
    public final yna n;
    public int r;

    public lc(String str) {
        super(str);
        this.n = new yna(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override
    public final void D0(Canvas canvas, p9d p9dVar) {
        d(p9dVar);
        c("shaderGradient", this.n, p9dVar.h, p9dVar.c, b(p9dVar));
        int alpha = Color.alpha(p9dVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, p9dVar);
    }
}
