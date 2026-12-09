package defpackage;

import android.graphics.Canvas;
import android.graphics.Shader;
public final class ic extends hc {
    public final qka n;

    public ic() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new qka(Shader.TileMode.CLAMP);
    }

    @Override
    public final void G(Canvas canvas, l4d l4dVar) {
        d(l4dVar);
        c("shaderGradient", this.n, l4dVar.a(), l4dVar.c, b(l4dVar));
        a(canvas, l4dVar);
    }
}
