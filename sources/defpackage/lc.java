package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;
public final class lc extends hc {
    public final ama n;
    public int r;

    public lc(String str) {
        super(str);
        this.n = new ama(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override
    public final void H(Canvas canvas, i6d i6dVar) {
        d(i6dVar);
        c("shaderGradient", this.n, i6dVar.h, i6dVar.c, b(i6dVar));
        int alpha = Color.alpha(i6dVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, i6dVar);
    }
}
