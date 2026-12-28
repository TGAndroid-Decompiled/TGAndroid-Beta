package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;
public final class id extends fd {
    public final wka n;
    public final wka r;

    public id() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform shader shaderGradientSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    half4 gradient = shaderGradient.eval(p);\n    half4 gradientSoftLight = shaderGradientSoftLight.eval(p);\n    return half4(mix(gradient.rgb, gradientSoftLight.rgb, a), 1.0);\n}\n");
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.n = new wka(tileMode);
        this.r = new wka(tileMode);
    }

    @Override
    public final void a0(Canvas canvas, xsf xsfVar) {
        d(xsfVar);
        boolean b = b(xsfVar);
        Bitmap bitmap = xsfVar.h;
        Matrix matrix = xsfVar.c;
        c("shaderGradient", this.n, bitmap, matrix, b);
        c("shaderGradientSoftLight", this.r, xsfVar.d(), matrix, b);
        a(canvas, xsfVar);
    }
}
