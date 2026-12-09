package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;
public final class kc extends hc {
    public final qka n;
    public final qka r;

    public kc() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform shader shaderGradientSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    half4 gradient = shaderGradient.eval(p);\n    half4 gradientSoftLight = shaderGradientSoftLight.eval(p);\n    return half4(mix(gradient.rgb, gradientSoftLight.rgb, a), 1.0);\n}\n");
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.n = new qka(tileMode);
        this.r = new qka(tileMode);
    }

    @Override
    public final void G(Canvas canvas, l4d l4dVar) {
        d(l4dVar);
        boolean b = b(l4dVar);
        Bitmap bitmap = l4dVar.h;
        Matrix matrix = l4dVar.c;
        c("shaderGradient", this.n, bitmap, matrix, b);
        c("shaderGradientSoftLight", this.r, l4dVar.d(), matrix, b);
        a(canvas, l4dVar);
    }
}
