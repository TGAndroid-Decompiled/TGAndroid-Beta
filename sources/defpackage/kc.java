package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;
public final class kc extends hc {
    public final ama n;
    public final ama r;

    public kc() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform shader shaderGradientSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    half4 gradient = shaderGradient.eval(p);\n    half4 gradientSoftLight = shaderGradientSoftLight.eval(p);\n    return half4(mix(gradient.rgb, gradientSoftLight.rgb, a), 1.0);\n}\n");
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.n = new ama(tileMode);
        this.r = new ama(tileMode);
    }

    @Override
    public final void H(Canvas canvas, i6d i6dVar) {
        d(i6dVar);
        boolean b = b(i6dVar);
        Bitmap bitmap = i6dVar.h;
        Matrix matrix = i6dVar.c;
        c("shaderGradient", this.n, bitmap, matrix, b);
        c("shaderGradientSoftLight", this.r, i6dVar.d(), matrix, b);
        a(canvas, i6dVar);
    }
}
