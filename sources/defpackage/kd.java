package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;
public final class kd extends hd {
    public final gga n;
    public final gga r;

    public kd() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform shader shaderGradientSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    half4 gradient = shaderGradient.eval(p);\n    half4 gradientSoftLight = shaderGradientSoftLight.eval(p);\n    return half4(mix(gradient.rgb, gradientSoftLight.rgb, a), 1.0);\n}\n");
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.n = new gga(tileMode);
        this.r = new gga(tileMode);
    }

    @Override
    public final void o0(Canvas canvas, l4g l4gVar) {
        d(l4gVar);
        boolean b = b(l4gVar);
        Bitmap bitmap = l4gVar.h;
        Matrix matrix = l4gVar.c;
        c("shaderGradient", this.n, bitmap, matrix, b);
        c("shaderGradientSoftLight", this.r, l4gVar.d(), matrix, b);
        a(canvas, l4gVar);
    }
}
