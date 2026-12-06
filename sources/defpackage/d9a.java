package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;
public final class d9a extends View {
    public final Paint a;
    public int b;
    public LinearGradient c;
    public final f9a d;

    public d9a(f9a f9aVar, Context context) {
        super(context);
        this.d = f9aVar;
        this.a = new Paint(1);
        this.b = svb.w0(svb.h5, f9aVar.H0);
        this.c = new LinearGradient(0.0f, 0.0f, 0.0f, ul.M(68.0f), new int[]{svb.r1(0.0f, this.b), this.b}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int w0 = svb.w0(svb.h5, this.d.H0);
        if (w0 != this.b) {
            this.b = w0;
            this.c = new LinearGradient(0.0f, 0.0f, 0.0f, ul.M(68.0f), new int[]{svb.r1(0.0f, w0), w0}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
        }
        LinearGradient linearGradient = this.c;
        Paint paint = this.a;
        paint.setShader(linearGradient);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
