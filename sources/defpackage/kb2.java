package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class kb2 extends TextView {
    public j2b a;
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
        j2b j2bVar = new j2b(10);
        this.a = j2bVar;
        j2bVar.N = 100;
        j2bVar.I = false;
        j2bVar.L = true;
        j2bVar.G = false;
        j2bVar.J = true;
        j2bVar.H = true;
        j2bVar.r = (byte) 1;
        j2bVar.w = 0.98f;
        j2bVar.v = 0.98f;
        j2bVar.u = 0.98f;
        j2bVar.g = false;
        j2bVar.o = 0.0f;
        j2bVar.x = (short) 750;
        j2bVar.y = (short) 750;
        j2bVar.c();
        RectF rectF = pl.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.a.a.set(rectF);
        this.a.b.set(rectF);
        this.a.f();
        this.b.reset();
        this.b.addRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, Path.Direction.CW);
    }
}
