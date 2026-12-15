package defpackage;

import android.graphics.Canvas;
import android.graphics.Shader;
public final class ic extends hc {
    public final yla n;

    public ic() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new yla(Shader.TileMode.CLAMP);
    }

    @Override
    public final void H(Canvas canvas, g6d g6dVar) {
        d(g6dVar);
        c("shaderGradient", this.n, g6dVar.a(), g6dVar.c, b(g6dVar));
        a(canvas, g6dVar);
    }
}
