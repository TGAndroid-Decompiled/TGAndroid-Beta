package defpackage;

import android.graphics.Bitmap;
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
        d(t1dVar);
        boolean b = b(t1dVar);
        Bitmap bitmap = t1dVar.h;
        Matrix matrix = t1dVar.c;
        c("shaderGradient", this.n, bitmap, matrix, b);
        c("shaderGradientSoftLight", this.r, t1dVar.d(), matrix, b);
        a(canvas, t1dVar);
    }
}
