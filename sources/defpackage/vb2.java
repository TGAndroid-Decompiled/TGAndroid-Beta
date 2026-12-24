package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class vb2 extends TextView {
    public u6b a;
    private final Path b;

    public vb2(Context context) {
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
        u6b u6bVar = new u6b(10);
        this.a = u6bVar;
        u6bVar.N = 100;
        u6bVar.I = false;
        u6bVar.L = true;
        u6bVar.G = false;
        u6bVar.J = true;
        u6bVar.H = true;
        u6bVar.r = (byte) 1;
        u6bVar.w = 0.98f;
        u6bVar.v = 0.98f;
        u6bVar.u = 0.98f;
        u6bVar.g = false;
        u6bVar.o = 0.0f;
        u6bVar.x = (short) 750;
        u6bVar.y = (short) 750;
        u6bVar.c();
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.a.a.set(rectF);
        this.a.b.set(rectF);
        this.a.f();
        this.b.reset();
        this.b.addRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, Path.Direction.CW);
    }
}
