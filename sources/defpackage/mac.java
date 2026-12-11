package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
public final class mac extends ShapeDrawable.ShaderFactory {
    public final br5 a;

    public mac(br5 br5Var) {
        this.a = br5Var;
    }

    @Override
    public final Shader resize(int i, int i2) {
        br5 br5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, br5Var.a, br5Var.b, Shader.TileMode.CLAMP);
    }
}
