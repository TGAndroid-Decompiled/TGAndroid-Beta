package defpackage;

import android.graphics.Canvas;
import android.graphics.Shader;
public final class ic extends hc {
    public final yna n;

    public ic() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new yna(Shader.TileMode.CLAMP);
    }

    @Override
    public final void D0(Canvas canvas, p9d p9dVar) {
        d(p9dVar);
        c("shaderGradient", this.n, p9dVar.a(), p9dVar.c, b(p9dVar));
        a(canvas, p9dVar);
    }
}
