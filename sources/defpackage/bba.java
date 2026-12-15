package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;
public final class bba extends View {
    public final Paint a;
    public int b;
    public LinearGradient c;
    public final dba d;

    public bba(dba dbaVar, Context context) {
        super(context);
        this.d = dbaVar;
        this.a = new Paint(1);
        this.b = gyb.u0(gyb.b5, dbaVar.H0);
        this.c = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(68.0f), new int[]{gyb.p1(0.0f, this.b), this.b}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int u0 = gyb.u0(gyb.b5, this.d.H0);
        if (u0 != this.b) {
            this.b = u0;
            this.c = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(68.0f), new int[]{gyb.p1(0.0f, u0), u0}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
        }
        LinearGradient linearGradient = this.c;
        Paint paint = this.a;
        paint.setShader(linearGradient);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
