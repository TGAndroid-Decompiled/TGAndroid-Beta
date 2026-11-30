package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
public final class e6c extends ShapeDrawable.ShaderFactory {
    public final rn5 a;

    public e6c(rn5 rn5Var) {
        this.a = rn5Var;
    }

    @Override
    public final Shader resize(int i, int i2) {
        rn5 rn5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, rn5Var.a, rn5Var.b, Shader.TileMode.CLAMP);
    }
}
