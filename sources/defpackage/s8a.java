package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;
public final class s8a extends View {
    public final Paint a;
    public int b;
    public LinearGradient c;
    public final u8a d;

    public s8a(u8a u8aVar, Context context) {
        super(context);
        this.d = u8aVar;
        this.a = new Paint(1);
        this.b = lvb.v0(lvb.h5, u8aVar.H0);
        this.c = new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(68.0f), new int[]{lvb.p1(0.0f, this.b), this.b}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int v0 = lvb.v0(lvb.h5, this.d.H0);
        if (v0 != this.b) {
            this.b = v0;
            this.c = new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(68.0f), new int[]{lvb.p1(0.0f, v0), v0}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
        }
        LinearGradient linearGradient = this.c;
        Paint paint = this.a;
        paint.setShader(linearGradient);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
