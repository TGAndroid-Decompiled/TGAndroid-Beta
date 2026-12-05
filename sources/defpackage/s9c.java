package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
public final class s9c extends ShapeDrawable.ShaderFactory {
    public final rp5 a;

    public s9c(rp5 rp5Var) {
        this.a = rp5Var;
    }

    @Override
    public final Shader resize(int i, int i2) {
        rp5 rp5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, rp5Var.a, rp5Var.b, Shader.TileMode.CLAMP);
    }
}
