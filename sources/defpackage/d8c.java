package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
public final class d8c extends ShapeDrawable.ShaderFactory {
    public final ip5 a;

    public d8c(ip5 ip5Var) {
        this.a = ip5Var;
    }

    @Override
    public final Shader resize(int i, int i2) {
        ip5 ip5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, ip5Var.a, ip5Var.b, Shader.TileMode.CLAMP);
    }
}
