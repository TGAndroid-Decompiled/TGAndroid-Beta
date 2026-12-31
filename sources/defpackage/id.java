package defpackage;

import android.graphics.Canvas;
import android.graphics.Shader;
public final class id extends hd {
    public final gga n;

    public id() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new gga(Shader.TileMode.CLAMP);
    }

    @Override
    public final void o0(Canvas canvas, l4g l4gVar) {
        d(l4gVar);
        c("shaderGradient", this.n, l4gVar.a(), l4gVar.c, b(l4gVar));
        a(canvas, l4gVar);
    }
}
