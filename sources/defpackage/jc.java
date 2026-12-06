package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;
public final class jc extends gc {
    public final vja n;
    public final vja r;

    public jc() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform shader shaderGradientSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    half4 gradient = shaderGradient.eval(p);\n    half4 gradientSoftLight = shaderGradientSoftLight.eval(p);\n    return half4(mix(gradient.rgb, gradientSoftLight.rgb, a), 1.0);\n}\n");
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.n = new vja(tileMode);
        this.r = new vja(tileMode);
    }

    @Override
    public final void B(Canvas canvas, q3d q3dVar) {
        d(q3dVar);
        boolean b = b(q3dVar);
        Bitmap bitmap = q3dVar.h;
        Matrix matrix = q3dVar.c;
        c("shaderGradient", this.n, bitmap, matrix, b);
        c("shaderGradientSoftLight", this.r, q3dVar.d(), matrix, b);
        a(canvas, q3dVar);
    }
}
