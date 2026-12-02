package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;
public final class l7a extends View {
    public final Paint a;
    public int b;
    public LinearGradient c;
    public final n7a d;

    public l7a(n7a n7aVar, Context context) {
        super(context);
        this.d = n7aVar;
        this.a = new Paint(1);
        this.b = xtb.v0(xtb.h5, n7aVar.H0);
        this.c = new LinearGradient(0.0f, 0.0f, 0.0f, ol.M(68.0f), new int[]{xtb.p1(0.0f, this.b), this.b}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int v0 = xtb.v0(xtb.h5, this.d.H0);
        if (v0 != this.b) {
            this.b = v0;
            this.c = new LinearGradient(0.0f, 0.0f, 0.0f, ol.M(68.0f), new int[]{xtb.p1(0.0f, v0), v0}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
        }
        LinearGradient linearGradient = this.c;
        Paint paint = this.a;
        paint.setShader(linearGradient);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
