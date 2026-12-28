package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;
public final class jd extends fd {
    public final wka n;
    public int r;

    public jd(String str) {
        super(str);
        this.n = new wka(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override
    public final void a0(Canvas canvas, xsf xsfVar) {
        d(xsfVar);
        c("shaderGradient", this.n, xsfVar.h, xsfVar.c, b(xsfVar));
        int alpha = Color.alpha(xsfVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, xsfVar);
    }
}
