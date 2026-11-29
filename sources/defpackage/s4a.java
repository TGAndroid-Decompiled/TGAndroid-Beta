package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;
public final class s4a extends View {
    public final Paint a;
    public int b;
    public LinearGradient c;
    public final u4a d;

    public s4a(u4a u4aVar, Context context) {
        super(context);
        this.d = u4aVar;
        this.a = new Paint(1);
        this.b = brb.v0(brb.h5, u4aVar.J0);
        this.c = new LinearGradient(0.0f, 0.0f, 0.0f, hm.L(68.0f), new int[]{brb.p1(0.0f, this.b), this.b}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int v0 = brb.v0(brb.h5, this.d.J0);
        if (v0 != this.b) {
            this.b = v0;
            this.c = new LinearGradient(0.0f, 0.0f, 0.0f, hm.L(68.0f), new int[]{brb.p1(0.0f, v0), v0}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
        }
        LinearGradient linearGradient = this.c;
        Paint paint = this.a;
        paint.setShader(linearGradient);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
