package defpackage;

import android.graphics.Canvas;
import android.graphics.Shader;
public final class hc extends gc {
    public final vja n;

    public hc() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new vja(Shader.TileMode.CLAMP);
    }

    @Override
    public final void B(Canvas canvas, q3d q3dVar) {
        d(q3dVar);
        c("shaderGradient", this.n, q3dVar.a(), q3dVar.c, b(q3dVar));
        a(canvas, q3dVar);
    }
}
