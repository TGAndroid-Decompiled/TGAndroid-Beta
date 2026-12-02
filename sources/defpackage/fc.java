package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;
public final class fc extends ec {
    public final dia n;

    public fc() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new dia(Shader.TileMode.CLAMP);
    }

    @Override
    public final void F(Canvas canvas, t1d t1dVar) {
        boolean z;
        c(t1dVar);
        Bitmap a = t1dVar.a();
        Matrix matrix = t1dVar.c;
        boolean z2 = this.h;
        Matrix matrix2 = this.f;
        if (z2 && matrix2.equals(matrix)) {
            z = false;
        } else {
            z = true;
            this.h = true;
            matrix2.set(matrix);
        }
        b("shaderGradient", this.n, a, matrix, z);
        a(canvas, t1dVar);
    }
}
