package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;
public final class lc extends hc {
    public final ula n;
    public int r;

    public lc(String str) {
        super(str);
        this.n = new ula(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override
    public final void H(Canvas canvas, u5d u5dVar) {
        d(u5dVar);
        c("shaderGradient", this.n, u5dVar.h, u5dVar.c, b(u5dVar));
        int alpha = Color.alpha(u5dVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, u5dVar);
    }
}
