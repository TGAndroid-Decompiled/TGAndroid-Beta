package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class ub2 extends TextView {
    public n3b a;
    private final Path b;

    public ub2(Context context) {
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
        n3b n3bVar = new n3b(10);
        this.a = n3bVar;
        n3bVar.N = 100;
        n3bVar.I = false;
        n3bVar.L = true;
        n3bVar.G = false;
        n3bVar.J = true;
        n3bVar.H = true;
        n3bVar.r = (byte) 1;
        n3bVar.w = 0.98f;
        n3bVar.v = 0.98f;
        n3bVar.u = 0.98f;
        n3bVar.g = false;
        n3bVar.o = 0.0f;
        n3bVar.x = (short) 750;
        n3bVar.y = (short) 750;
        n3bVar.c();
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.a.a.set(rectF);
        this.a.b.set(rectF);
        this.a.f();
        this.b.reset();
        this.b.addRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, Path.Direction.CW);
    }
}
