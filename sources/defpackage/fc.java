package defpackage;

import android.graphics.Canvas;
import android.graphics.Shader;
public final class fc extends ec {
    public final kja n;

    public fc() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new kja(Shader.TileMode.CLAMP);
    }

    @Override
    public final void D(Canvas canvas, j3d j3dVar) {
        d(j3dVar);
        c("shaderGradient", this.n, j3dVar.a(), j3dVar.c, b(j3dVar));
        a(canvas, j3dVar);
    }
}
