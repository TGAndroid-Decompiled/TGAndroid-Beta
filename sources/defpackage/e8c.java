package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
public final class e8c extends ShapeDrawable.ShaderFactory {
    public final jp5 a;

    public e8c(jp5 jp5Var) {
        this.a = jp5Var;
    }

    @Override
    public final Shader resize(int i, int i2) {
        jp5 jp5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, jp5Var.a, jp5Var.b, Shader.TileMode.CLAMP);
    }
}
