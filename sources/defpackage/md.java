package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;
public final class md extends jd {
    public final ova n;
    public final ova r;

    public md() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform shader shaderGradientSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    half4 gradient = shaderGradient.eval(p);\n    half4 gradientSoftLight = shaderGradientSoftLight.eval(p);\n    return half4(mix(gradient.rgb, gradientSoftLight.rgb, a), 1.0);\n}\n");
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.n = new ova(tileMode);
        this.r = new ova(tileMode);
    }

    @Override
    public final void u0(Canvas canvas, fjd fjdVar) {
        d(fjdVar);
        boolean b = b(fjdVar);
        Bitmap bitmap = fjdVar.h;
        Matrix matrix = fjdVar.c;
        c("shaderGradient", this.n, bitmap, matrix, b);
        c("shaderGradientSoftLight", this.r, fjdVar.d(), matrix, b);
        a(canvas, fjdVar);
    }
}
