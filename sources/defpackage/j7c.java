package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
public final class j7c extends ShapeDrawable.ShaderFactory {
    public final po5 a;

    public j7c(po5 po5Var) {
        this.a = po5Var;
    }

    @Override
    public final Shader resize(int i, int i2) {
        po5 po5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, po5Var.a, po5Var.b, Shader.TileMode.CLAMP);
    }
}
