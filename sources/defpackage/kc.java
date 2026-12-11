package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;
public final class kc extends gc {
    public final kka n;
    public int r;

    public kc(String str) {
        super(str);
        this.n = new kka(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override
    public final void E(Canvas canvas, b4d b4dVar) {
        d(b4dVar);
        c("shaderGradient", this.n, b4dVar.h, b4dVar.c, b(b4dVar));
        int alpha = Color.alpha(b4dVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, b4dVar);
    }
}
