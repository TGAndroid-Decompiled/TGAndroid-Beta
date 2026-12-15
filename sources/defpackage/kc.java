package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;
public final class kc extends hc {
    public final xla n;
    public final xla r;

    public kc() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform shader shaderGradientSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    half4 gradient = shaderGradient.eval(p);\n    half4 gradientSoftLight = shaderGradientSoftLight.eval(p);\n    return half4(mix(gradient.rgb, gradientSoftLight.rgb, a), 1.0);\n}\n");
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.n = new xla(tileMode);
        this.r = new xla(tileMode);
    }

    @Override
    public final void H(Canvas canvas, e6d e6dVar) {
        d(e6dVar);
        boolean b = b(e6dVar);
        Bitmap bitmap = e6dVar.h;
        Matrix matrix = e6dVar.c;
        c("shaderGradient", this.n, bitmap, matrix, b);
        c("shaderGradientSoftLight", this.r, e6dVar.d(), matrix, b);
        a(canvas, e6dVar);
    }
}
