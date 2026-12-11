package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;
public final class jc extends gc {
    public final kka n;
    public final kka r;

    public jc() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform shader shaderGradientSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    half4 gradient = shaderGradient.eval(p);\n    half4 gradientSoftLight = shaderGradientSoftLight.eval(p);\n    return half4(mix(gradient.rgb, gradientSoftLight.rgb, a), 1.0);\n}\n");
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.n = new kka(tileMode);
        this.r = new kka(tileMode);
    }

    @Override
    public final void E(Canvas canvas, b4d b4dVar) {
        d(b4dVar);
        boolean b = b(b4dVar);
        Bitmap bitmap = b4dVar.h;
        Matrix matrix = b4dVar.c;
        c("shaderGradient", this.n, bitmap, matrix, b);
        c("shaderGradientSoftLight", this.r, b4dVar.d(), matrix, b);
        a(canvas, b4dVar);
    }
}
