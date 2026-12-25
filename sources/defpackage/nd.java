package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;
public final class nd extends jd {
    public final oua n;
    public int r;

    public nd(String str) {
        super(str);
        this.n = new oua(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override
    public final void t0(Canvas canvas, vhd vhdVar) {
        d(vhdVar);
        c("shaderGradient", this.n, vhdVar.h, vhdVar.c, b(vhdVar));
        int alpha = Color.alpha(vhdVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, vhdVar);
    }
}
