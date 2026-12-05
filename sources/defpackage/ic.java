package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;
public final class ic extends ec {
    public final kja n;
    public int r;

    public ic(String str) {
        super(str);
        this.n = new kja(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override
    public final void D(Canvas canvas, j3d j3dVar) {
        d(j3dVar);
        c("shaderGradient", this.n, j3dVar.h, j3dVar.c, b(j3dVar));
        int alpha = Color.alpha(j3dVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, j3dVar);
    }
}
