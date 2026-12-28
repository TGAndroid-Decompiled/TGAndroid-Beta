package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
public final class jxe extends ShapeDrawable.ShaderFactory {
    public final cs5 a;

    public jxe(cs5 cs5Var) {
        this.a = cs5Var;
    }

    @Override
    public final Shader resize(int i, int i2) {
        cs5 cs5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, cs5Var.a, cs5Var.b, Shader.TileMode.CLAMP);
    }
}
