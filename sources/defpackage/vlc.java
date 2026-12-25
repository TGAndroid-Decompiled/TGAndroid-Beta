package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
public final class vlc extends ShapeDrawable.ShaderFactory {
    public final wx5 a;

    public vlc(wx5 wx5Var) {
        this.a = wx5Var;
    }

    @Override
    public final Shader resize(int i, int i2) {
        wx5 wx5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, wx5Var.a, wx5Var.b, Shader.TileMode.CLAMP);
    }
}
