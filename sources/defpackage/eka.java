package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;
public final class eka extends View {
    public final Paint a;
    public int b;
    public LinearGradient c;
    public final gka d;

    public eka(gka gkaVar, Context context) {
        super(context);
        this.d = gkaVar;
        this.a = new Paint(1);
        this.b = ord.u0(ord.b5, gkaVar.K0);
        this.c = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(68.0f), new int[]{ord.q1(0.0f, this.b), this.b}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int u0 = ord.u0(ord.b5, this.d.K0);
        if (u0 != this.b) {
            this.b = u0;
            this.c = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(68.0f), new int[]{ord.q1(0.0f, u0), u0}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
        }
        LinearGradient linearGradient = this.c;
        Paint paint = this.a;
        paint.setShader(linearGradient);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
