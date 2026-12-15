package defpackage;

import android.graphics.Canvas;
import android.graphics.Shader;
public final class ic extends hc {
    public final ula n;

    public ic() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new ula(Shader.TileMode.CLAMP);
    }

    @Override
    public final void H(Canvas canvas, u5d u5dVar) {
        d(u5dVar);
        c("shaderGradient", this.n, u5dVar.a(), u5dVar.c, b(u5dVar));
        a(canvas, u5dVar);
    }
}
