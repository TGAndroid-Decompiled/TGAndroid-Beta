package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
public final class efc extends ShapeDrawable.ShaderFactory {
    public final ms5 a;

    public efc(ms5 ms5Var) {
        this.a = ms5Var;
    }

    @Override
    public final Shader resize(int i, int i2) {
        ms5 ms5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, ms5Var.a, ms5Var.b, Shader.TileMode.CLAMP);
    }
}
