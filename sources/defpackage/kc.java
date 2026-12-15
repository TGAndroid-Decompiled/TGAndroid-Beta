package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;
public final class kc extends hc {
    public final ula n;
    public final ula r;

    public kc() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform shader shaderGradientSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    half4 gradient = shaderGradient.eval(p);\n    half4 gradientSoftLight = shaderGradientSoftLight.eval(p);\n    return half4(mix(gradient.rgb, gradientSoftLight.rgb, a), 1.0);\n}\n");
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.n = new ula(tileMode);
        this.r = new ula(tileMode);
    }

    @Override
    public final void H(Canvas canvas, u5d u5dVar) {
        d(u5dVar);
        boolean b = b(u5dVar);
        Bitmap bitmap = u5dVar.h;
        Matrix matrix = u5dVar.c;
        c("shaderGradient", this.n, bitmap, matrix, b);
        c("shaderGradientSoftLight", this.r, u5dVar.d(), matrix, b);
        a(canvas, u5dVar);
    }
}
