package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;
public final class kc extends hc {
    public final yta n;
    public final yta r;

    public kc() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform shader shaderGradientSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    half4 gradient = shaderGradient.eval(p);\n    half4 gradientSoftLight = shaderGradientSoftLight.eval(p);\n    return half4(mix(gradient.rgb, gradientSoftLight.rgb, a), 1.0);\n}\n");
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.n = new yta(tileMode);
        this.r = new yta(tileMode);
    }

    @Override
    public final void v(Canvas canvas, qgd qgdVar) {
        d(qgdVar);
        boolean b = b(qgdVar);
        Bitmap bitmap = qgdVar.h;
        Matrix matrix = qgdVar.c;
        c("shaderGradient", this.n, bitmap, matrix, b);
        c("shaderGradientSoftLight", this.r, qgdVar.d(), matrix, b);
        a(canvas, qgdVar);
    }
}
