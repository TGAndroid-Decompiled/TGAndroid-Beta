package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
public final class mcc extends ShapeDrawable.ShaderFactory {
    public final yr5 a;

    public mcc(yr5 yr5Var) {
        this.a = yr5Var;
    }

    @Override
    public final Shader resize(int i, int i2) {
        yr5 yr5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, yr5Var.a, yr5Var.b, Shader.TileMode.CLAMP);
    }
}
