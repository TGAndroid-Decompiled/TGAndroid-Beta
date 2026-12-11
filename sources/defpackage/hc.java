package defpackage;

import android.graphics.Canvas;
import android.graphics.Shader;
public final class hc extends gc {
    public final kka n;

    public hc() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new kka(Shader.TileMode.CLAMP);
    }

    @Override
    public final void E(Canvas canvas, b4d b4dVar) {
        d(b4dVar);
        c("shaderGradient", this.n, b4dVar.a(), b4dVar.c, b(b4dVar));
        a(canvas, b4dVar);
    }
}
