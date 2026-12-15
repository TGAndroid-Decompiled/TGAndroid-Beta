package defpackage;

import android.graphics.Canvas;
import android.graphics.Shader;
public final class ic extends hc {
    public final ama n;

    public ic() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new ama(Shader.TileMode.CLAMP);
    }

    @Override
    public final void H(Canvas canvas, i6d i6dVar) {
        d(i6dVar);
        c("shaderGradient", this.n, i6dVar.a(), i6dVar.c, b(i6dVar));
        a(canvas, i6dVar);
    }
}
