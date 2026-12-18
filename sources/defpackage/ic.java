package defpackage;

import android.graphics.Canvas;
import android.graphics.Shader;
public final class ic extends hc {
    public final yta n;

    public ic() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new yta(Shader.TileMode.CLAMP);
    }

    @Override
    public final void v(Canvas canvas, qgd qgdVar) {
        d(qgdVar);
        c("shaderGradient", this.n, qgdVar.a(), qgdVar.c, b(qgdVar));
        a(canvas, qgdVar);
    }
}
