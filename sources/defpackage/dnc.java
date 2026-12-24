package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
public final class dnc extends ShapeDrawable.ShaderFactory {
    public final ay5 a;

    public dnc(ay5 ay5Var) {
        this.a = ay5Var;
    }

    @Override
    public final Shader resize(int i, int i2) {
        ay5 ay5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, ay5Var.a, ay5Var.b, Shader.TileMode.CLAMP);
    }
}
