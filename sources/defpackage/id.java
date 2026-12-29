package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;
public final class id extends fd {
    public final rma n;
    public final rma r;

    public id() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform shader shaderGradientSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    half4 gradient = shaderGradient.eval(p);\n    half4 gradientSoftLight = shaderGradientSoftLight.eval(p);\n    return half4(mix(gradient.rgb, gradientSoftLight.rgb, a), 1.0);\n}\n");
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.n = new rma(tileMode);
        this.r = new rma(tileMode);
    }

    @Override
    public final void Z(Canvas canvas, rwf rwfVar) {
        d(rwfVar);
        boolean b = b(rwfVar);
        Bitmap bitmap = rwfVar.h;
        Matrix matrix = rwfVar.c;
        c("shaderGradient", this.n, bitmap, matrix, b);
        c("shaderGradientSoftLight", this.r, rwfVar.d(), matrix, b);
        a(canvas, rwfVar);
    }
}
