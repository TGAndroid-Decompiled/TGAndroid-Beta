package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class sb2 extends TextView {
    public j3b a;
    private final Path b;

    public sb2(Context context) {
        super(context);
        this.b = new Path();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.a != null) {
            canvas.save();
            canvas.clipPath(this.b);
            this.a.d(canvas);
            canvas.restore();
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        j3b j3bVar = new j3b(10);
        this.a = j3bVar;
        j3bVar.N = 100;
        j3bVar.I = false;
        j3bVar.L = true;
        j3bVar.G = false;
        j3bVar.J = true;
        j3bVar.H = true;
        j3bVar.r = (byte) 1;
        j3bVar.w = 0.98f;
        j3bVar.v = 0.98f;
        j3bVar.u = 0.98f;
        j3bVar.g = false;
        j3bVar.o = 0.0f;
        j3bVar.x = (short) 750;
        j3bVar.y = (short) 750;
        j3bVar.c();
        RectF rectF = am.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.a.a.set(rectF);
        this.a.b.set(rectF);
        this.a.f();
        this.b.reset();
        this.b.addRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, Path.Direction.CW);
    }
}
