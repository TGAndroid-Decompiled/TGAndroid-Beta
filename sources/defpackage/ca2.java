package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class ca2 extends TextView {
    public rxa a;
    private final Path b;

    public ca2(Context context) {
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
        rxa rxaVar = new rxa(10);
        this.a = rxaVar;
        rxaVar.N = 100;
        rxaVar.I = false;
        rxaVar.L = true;
        rxaVar.G = false;
        rxaVar.J = true;
        rxaVar.H = true;
        rxaVar.r = (byte) 1;
        rxaVar.w = 0.98f;
        rxaVar.v = 0.98f;
        rxaVar.u = 0.98f;
        rxaVar.g = false;
        rxaVar.o = 0.0f;
        rxaVar.x = (short) 750;
        rxaVar.y = (short) 750;
        rxaVar.c();
        RectF rectF = gl.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.a.a.set(rectF);
        this.a.b.set(rectF);
        this.a.f();
        this.b.reset();
        this.b.addRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, Path.Direction.CW);
    }
}
