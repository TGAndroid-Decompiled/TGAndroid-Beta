package defpackage;

import android.graphics.Canvas;
import android.graphics.Shader;
public final class gd extends fd {
    public final wka n;

    public gd() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new wka(Shader.TileMode.CLAMP);
    }

    @Override
    public final void a0(Canvas canvas, xsf xsfVar) {
        d(xsfVar);
        c("shaderGradient", this.n, xsfVar.a(), xsfVar.c, b(xsfVar));
        a(canvas, xsfVar);
    }
}
