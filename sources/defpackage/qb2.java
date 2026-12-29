package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class qb2 extends TextView {
    public b5b a;
    private final Path b;

    public qb2(Context context) {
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
        b5b b5bVar = new b5b(10);
        this.a = b5bVar;
        b5bVar.N = 100;
        b5bVar.I = false;
        b5bVar.L = true;
        b5bVar.G = false;
        b5bVar.J = true;
        b5bVar.H = true;
        b5bVar.r = (byte) 1;
        b5bVar.w = 0.98f;
        b5bVar.v = 0.98f;
        b5bVar.u = 0.98f;
        b5bVar.g = false;
        b5bVar.o = 0.0f;
        b5bVar.x = (short) 750;
        b5bVar.y = (short) 750;
        b5bVar.c();
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.a.a.set(rectF);
        this.a.b.set(rectF);
        this.a.f();
        this.b.reset();
        this.b.addRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, Path.Direction.CW);
    }
}
