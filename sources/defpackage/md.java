package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;
public final class md extends jd {
    public final oua n;
    public final oua r;

    public md() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform shader shaderGradientSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    half4 gradient = shaderGradient.eval(p);\n    half4 gradientSoftLight = shaderGradientSoftLight.eval(p);\n    return half4(mix(gradient.rgb, gradientSoftLight.rgb, a), 1.0);\n}\n");
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.n = new oua(tileMode);
        this.r = new oua(tileMode);
    }

    @Override
    public final void t0(Canvas canvas, vhd vhdVar) {
        d(vhdVar);
        boolean b = b(vhdVar);
        Bitmap bitmap = vhdVar.h;
        Matrix matrix = vhdVar.c;
        c("shaderGradient", this.n, bitmap, matrix, b);
        c("shaderGradientSoftLight", this.r, vhdVar.d(), matrix, b);
        a(canvas, vhdVar);
    }
}
