package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;
public final class nd extends jd {
    public final gva n;
    public int r;

    public nd(String str) {
        super(str);
        this.n = new gva(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override
    public final void j0(Canvas canvas, m2f m2fVar) {
        d(m2fVar);
        c("shaderGradient", this.n, m2fVar.h, m2fVar.c, b(m2fVar));
        int alpha = Color.alpha(m2fVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, m2fVar);
    }
}
