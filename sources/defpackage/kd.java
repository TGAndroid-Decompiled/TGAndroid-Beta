package defpackage;

import android.graphics.Canvas;
import android.graphics.Shader;
public final class kd extends jd {
    public final gva n;

    public kd() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new gva(Shader.TileMode.CLAMP);
    }

    @Override
    public final void j0(Canvas canvas, m2f m2fVar) {
        d(m2fVar);
        c("shaderGradient", this.n, m2fVar.a(), m2fVar.c, b(m2fVar));
        a(canvas, m2fVar);
    }
}
