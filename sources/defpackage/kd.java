package defpackage;

import android.graphics.Canvas;
import android.graphics.Shader;
public final class kd extends jd {
    public final ova n;

    public kd() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new ova(Shader.TileMode.CLAMP);
    }

    @Override
    public final void u0(Canvas canvas, fjd fjdVar) {
        d(fjdVar);
        c("shaderGradient", this.n, fjdVar.a(), fjdVar.c, b(fjdVar));
        a(canvas, fjdVar);
    }
}
