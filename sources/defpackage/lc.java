package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;
public final class lc extends hc {
    public final qka n;
    public int r;

    public lc(String str) {
        super(str);
        this.n = new qka(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override
    public final void G(Canvas canvas, l4d l4dVar) {
        d(l4dVar);
        c("shaderGradient", this.n, l4dVar.h, l4dVar.c, b(l4dVar));
        int alpha = Color.alpha(l4dVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, l4dVar);
    }
}
