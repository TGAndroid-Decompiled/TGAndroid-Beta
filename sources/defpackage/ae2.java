package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class ae2 extends TextView {
    public seb a;
    private final Path b;

    public ae2(Context context) {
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
        seb sebVar = new seb(10);
        this.a = sebVar;
        sebVar.N = 100;
        sebVar.I = false;
        sebVar.L = true;
        sebVar.G = false;
        sebVar.J = true;
        sebVar.H = true;
        sebVar.r = (byte) 1;
        sebVar.w = 0.98f;
        sebVar.v = 0.98f;
        sebVar.u = 0.98f;
        sebVar.g = false;
        sebVar.o = 0.0f;
        sebVar.x = (short) 750;
        sebVar.y = (short) 750;
        sebVar.c();
        RectF rectF = cn.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.a.a.set(rectF);
        this.a.b.set(rectF);
        this.a.f();
        this.b.reset();
        this.b.addRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, Path.Direction.CW);
    }
}
