package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
public final class l2b extends j2b {
    public final Paint c;
    public final Matrix d;
    public final RadialGradient e;
    public final int f;
    public final int g;
    public final int h;

    public l2b(rpc rpcVar) {
        this.a = rpcVar.name;
        this.b = pzh.a(rpcVar);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new Matrix();
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, nm.M(200.0f), new int[]{rpcVar.center_color | (-16777216), rpcVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.e = radialGradient;
        paint.setShader(radialGradient);
        this.g = rpcVar.text_color | (-16777216);
        int i = rpcVar.pattern_color;
        this.h = i | (-16777216);
        this.f = ro2.f(0.25f, rpcVar.edge_color | (-16777216), i | (-16777216));
    }
}
