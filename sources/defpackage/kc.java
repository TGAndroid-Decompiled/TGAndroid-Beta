package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;
public final class kc extends hc {
    public final yla n;
    public final yla r;

    public kc() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform shader shaderGradientSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    half4 gradient = shaderGradient.eval(p);\n    half4 gradientSoftLight = shaderGradientSoftLight.eval(p);\n    return half4(mix(gradient.rgb, gradientSoftLight.rgb, a), 1.0);\n}\n");
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.n = new yla(tileMode);
        this.r = new yla(tileMode);
    }

    @Override
    public final void H(Canvas canvas, g6d g6dVar) {
        d(g6dVar);
        boolean b = b(g6dVar);
        Bitmap bitmap = g6dVar.h;
        Matrix matrix = g6dVar.c;
        c("shaderGradient", this.n, bitmap, matrix, b);
        c("shaderGradientSoftLight", this.r, g6dVar.d(), matrix, b);
        a(canvas, g6dVar);
    }
}
