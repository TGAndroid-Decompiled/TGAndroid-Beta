package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;
public final class hc extends ec {
    public final cia n;
    public final cia r;

    public hc() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform shader shaderGradientSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    half4 gradient = shaderGradient.eval(p);\n    half4 gradientSoftLight = shaderGradientSoftLight.eval(p);\n    return half4(mix(gradient.rgb, gradientSoftLight.rgb, a), 1.0);\n}\n");
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.n = new cia(tileMode);
        this.r = new cia(tileMode);
    }

    @Override
    public final void F(Canvas canvas, s1d s1dVar) {
        boolean z;
        c(s1dVar);
        Matrix matrix = s1dVar.c;
        boolean z2 = this.h;
        Matrix matrix2 = this.f;
        if (z2 && matrix2.equals(matrix)) {
            z = false;
        } else {
            z = true;
            this.h = true;
            matrix2.set(matrix);
        }
        boolean z3 = z;
        b("shaderGradient", this.n, s1dVar.h, matrix, z3);
        b("shaderGradientSoftLight", this.r, s1dVar.d(), matrix, z3);
        a(canvas, s1dVar);
    }
}
