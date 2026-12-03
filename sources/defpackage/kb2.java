package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class kb2 extends TextView {
    public v0b a;
    private final Path b;

    public kb2(Context context) {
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
        v0b v0bVar = new v0b(10);
        this.a = v0bVar;
        v0bVar.N = 100;
        v0bVar.I = false;
        v0bVar.L = true;
        v0bVar.G = false;
        v0bVar.J = true;
        v0bVar.H = true;
        v0bVar.r = (byte) 1;
        v0bVar.w = 0.98f;
        v0bVar.v = 0.98f;
        v0bVar.u = 0.98f;
        v0bVar.g = false;
        v0bVar.o = 0.0f;
        v0bVar.x = (short) 750;
        v0bVar.y = (short) 750;
        v0bVar.c();
        RectF rectF = ol.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.a.a.set(rectF);
        this.a.b.set(rectF);
        this.a.f();
        this.b.reset();
        this.b.addRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, Path.Direction.CW);
    }
}
