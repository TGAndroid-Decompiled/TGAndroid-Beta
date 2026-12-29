package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
public final class m0f extends ShapeDrawable.ShaderFactory {
    public final es5 a;

    public m0f(es5 es5Var) {
        this.a = es5Var;
    }

    @Override
    public final Shader resize(int i, int i2) {
        es5 es5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, es5Var.a, es5Var.b, Shader.TileMode.CLAMP);
    }
}
