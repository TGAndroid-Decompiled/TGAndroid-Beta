package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
public final class g7c extends ShapeDrawable.ShaderFactory {
    public final oo5 a;

    public g7c(oo5 oo5Var) {
        this.a = oo5Var;
    }

    @Override
    public final Shader resize(int i, int i2) {
        oo5 oo5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, oo5Var.a, oo5Var.b, Shader.TileMode.CLAMP);
    }
}
