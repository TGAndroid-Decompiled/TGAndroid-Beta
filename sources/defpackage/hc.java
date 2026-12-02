package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;
public final class hc extends ec {
    public final dia n;
    public final dia r;

    public hc() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform shader shaderGradientSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    half4 gradient = shaderGradient.eval(p);\n    half4 gradientSoftLight = shaderGradientSoftLight.eval(p);\n    return half4(mix(gradient.rgb, gradientSoftLight.rgb, a), 1.0);\n}\n");
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.n = new dia(tileMode);
        this.r = new dia(tileMode);
    }

    @Override
    public final void F(Canvas canvas, t1d t1dVar) {
        boolean z;
        c(t1dVar);
        Matrix matrix = t1dVar.c;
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
        b("shaderGradient", this.n, t1dVar.h, matrix, z3);
        b("shaderGradientSoftLight", this.r, t1dVar.d(), matrix, z3);
        a(canvas, t1dVar);
    }
}
