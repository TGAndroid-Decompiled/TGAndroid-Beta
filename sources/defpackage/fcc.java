package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
public final class fcc extends ShapeDrawable.ShaderFactory {
    public final wr5 a;

    public fcc(wr5 wr5Var) {
        this.a = wr5Var;
    }

    @Override
    public final Shader resize(int i, int i2) {
        wr5 wr5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, wr5Var.a, wr5Var.b, Shader.TileMode.CLAMP);
    }
}
