package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
public final class qcc extends ShapeDrawable.ShaderFactory {
    public final bs5 a;

    public qcc(bs5 bs5Var) {
        this.a = bs5Var;
    }

    @Override
    public final Shader resize(int i, int i2) {
        bs5 bs5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, bs5Var.a, bs5Var.b, Shader.TileMode.CLAMP);
    }
}
