package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
public final class e8c extends ShapeDrawable.ShaderFactory {
    public final kp5 a;

    public e8c(kp5 kp5Var) {
        this.a = kp5Var;
    }

    @Override
    public final Shader resize(int i, int i2) {
        kp5 kp5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, kp5Var.a, kp5Var.b, Shader.TileMode.CLAMP);
    }
}
