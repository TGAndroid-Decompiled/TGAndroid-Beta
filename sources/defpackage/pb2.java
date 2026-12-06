package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class pb2 extends TextView {
    public s2b a;
    private final Path b;

    public pb2(Context context) {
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
        s2b s2bVar = new s2b(10);
        this.a = s2bVar;
        s2bVar.N = 100;
        s2bVar.I = false;
        s2bVar.L = true;
        s2bVar.G = false;
        s2bVar.J = true;
        s2bVar.H = true;
        s2bVar.r = (byte) 1;
        s2bVar.w = 0.98f;
        s2bVar.v = 0.98f;
        s2bVar.u = 0.98f;
        s2bVar.g = false;
        s2bVar.o = 0.0f;
        s2bVar.x = (short) 750;
        s2bVar.y = (short) 750;
        s2bVar.c();
        RectF rectF = ul.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.a.a.set(rectF);
        this.a.b.set(rectF);
        this.a.f();
        this.b.reset();
        this.b.addRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, Path.Direction.CW);
    }
}
