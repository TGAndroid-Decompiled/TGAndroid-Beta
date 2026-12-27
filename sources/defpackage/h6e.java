package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
public final class h6e extends ShapeDrawable.ShaderFactory {
    public final rx5 a;

    public h6e(rx5 rx5Var) {
        this.a = rx5Var;
    }

    @Override
    public final Shader resize(int i, int i2) {
        rx5 rx5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, rx5Var.a, rx5Var.b, Shader.TileMode.CLAMP);
    }
}
