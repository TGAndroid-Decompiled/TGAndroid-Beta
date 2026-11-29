package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
public final class h5c extends ShapeDrawable.ShaderFactory {
    public final in5 a;

    public h5c(in5 in5Var) {
        this.a = in5Var;
    }

    @Override
    public final Shader resize(int i, int i2) {
        in5 in5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, in5Var.a, in5Var.b, Shader.TileMode.CLAMP);
    }
}
