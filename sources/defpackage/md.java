package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;
public final class md extends jd {
    public final gva n;
    public final gva r;

    public md() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform shader shaderGradientSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    half4 gradient = shaderGradient.eval(p);\n    half4 gradientSoftLight = shaderGradientSoftLight.eval(p);\n    return half4(mix(gradient.rgb, gradientSoftLight.rgb, a), 1.0);\n}\n");
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.n = new gva(tileMode);
        this.r = new gva(tileMode);
    }

    @Override
    public final void j0(Canvas canvas, m2f m2fVar) {
        d(m2fVar);
        boolean b = b(m2fVar);
        Bitmap bitmap = m2fVar.h;
        Matrix matrix = m2fVar.c;
        c("shaderGradient", this.n, bitmap, matrix, b);
        c("shaderGradientSoftLight", this.r, m2fVar.d(), matrix, b);
        a(canvas, m2fVar);
    }
}
