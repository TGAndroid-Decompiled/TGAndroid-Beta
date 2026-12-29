package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
public final class e4b extends c4b {
    public final Paint c;
    public final Matrix d;
    public final RadialGradient e;
    public final int f;
    public final int g;
    public final int h;

    public e4b(jsc jscVar) {
        this.a = jscVar.name;
        this.b = h3i.a(jscVar);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new Matrix();
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, nm.M(200.0f), new int[]{jscVar.center_color | (-16777216), jscVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.e = radialGradient;
        paint.setShader(radialGradient);
        this.g = jscVar.text_color | (-16777216);
        int i = jscVar.pattern_color;
        this.h = i | (-16777216);
        this.f = so2.f(0.25f, jscVar.edge_color | (-16777216), i | (-16777216));
    }
}
