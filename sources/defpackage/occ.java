package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
public final class occ extends ShapeDrawable.ShaderFactory {
    public final zr5 a;

    public occ(zr5 zr5Var) {
        this.a = zr5Var;
    }

    @Override
    public final Shader resize(int i, int i2) {
        zr5 zr5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, zr5Var.a, zr5Var.b, Shader.TileMode.CLAMP);
    }
}
