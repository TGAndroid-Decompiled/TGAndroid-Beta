package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;
public final class kja extends View {
    public final Paint a;
    public int b;
    public LinearGradient c;
    public final mja d;

    public kja(mja mjaVar, Context context) {
        super(context);
        this.d = mjaVar;
        this.a = new Paint(1);
        this.b = d7c.u0(d7c.b5, mjaVar.K0);
        this.c = new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(68.0f), new int[]{d7c.q1(0.0f, this.b), this.b}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int u0 = d7c.u0(d7c.b5, this.d.K0);
        if (u0 != this.b) {
            this.b = u0;
            this.c = new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(68.0f), new int[]{d7c.q1(0.0f, u0), u0}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
        }
        LinearGradient linearGradient = this.c;
        Paint paint = this.a;
        paint.setShader(linearGradient);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
