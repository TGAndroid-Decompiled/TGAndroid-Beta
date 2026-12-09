package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
public final class sac extends ShapeDrawable.ShaderFactory {
    public final cr5 a;

    public sac(cr5 cr5Var) {
        this.a = cr5Var;
    }

    @Override
    public final Shader resize(int i, int i2) {
        cr5 cr5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, cr5Var.a, cr5Var.b, Shader.TileMode.CLAMP);
    }
}
