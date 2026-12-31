package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;
public final class ld extends hd {
    public final gga n;
    public int r;

    public ld(String str) {
        super(str);
        this.n = new gga(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override
    public final void o0(Canvas canvas, l4g l4gVar) {
        d(l4gVar);
        c("shaderGradient", this.n, l4gVar.h, l4gVar.c, b(l4gVar));
        int alpha = Color.alpha(l4gVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, l4gVar);
    }
}
