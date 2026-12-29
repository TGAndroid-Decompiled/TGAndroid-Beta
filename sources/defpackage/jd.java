package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;
public final class jd extends fd {
    public final rma n;
    public int r;

    public jd(String str) {
        super(str);
        this.n = new rma(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override
    public final void Z(Canvas canvas, rwf rwfVar) {
        d(rwfVar);
        c("shaderGradient", this.n, rwfVar.h, rwfVar.c, b(rwfVar));
        int alpha = Color.alpha(rwfVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, rwfVar);
    }
}
