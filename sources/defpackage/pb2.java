package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class pb2 extends TextView {
    public i3b a;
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
        i3b i3bVar = new i3b(10);
        this.a = i3bVar;
        i3bVar.N = 100;
        i3bVar.I = false;
        i3bVar.L = true;
        i3bVar.G = false;
        i3bVar.J = true;
        i3bVar.H = true;
        i3bVar.r = (byte) 1;
        i3bVar.w = 0.98f;
        i3bVar.v = 0.98f;
        i3bVar.u = 0.98f;
        i3bVar.g = false;
        i3bVar.o = 0.0f;
        i3bVar.x = (short) 750;
        i3bVar.y = (short) 750;
        i3bVar.c();
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.a.a.set(rectF);
        this.a.b.set(rectF);
        this.a.f();
        this.b.reset();
        this.b.addRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, Path.Direction.CW);
    }
}
