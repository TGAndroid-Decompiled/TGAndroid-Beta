package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;
public final class kc extends gc {
    public final vja n;
    public int r;

    public kc(String str) {
        super(str);
        this.n = new vja(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override
    public final void B(Canvas canvas, q3d q3dVar) {
        d(q3dVar);
        c("shaderGradient", this.n, q3dVar.h, q3dVar.c, b(q3dVar));
        int alpha = Color.alpha(q3dVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, q3dVar);
    }
}
