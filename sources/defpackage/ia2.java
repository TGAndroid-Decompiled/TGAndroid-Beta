package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class ia2 extends TextView {
    public fya a;
    private final Path b;

    public ia2(Context context) {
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
        fya fyaVar = new fya(10);
        this.a = fyaVar;
        fyaVar.N = 100;
        fyaVar.I = false;
        fyaVar.L = true;
        fyaVar.G = false;
        fyaVar.J = true;
        fyaVar.H = true;
        fyaVar.r = (byte) 1;
        fyaVar.w = 0.98f;
        fyaVar.v = 0.98f;
        fyaVar.u = 0.98f;
        fyaVar.g = false;
        fyaVar.o = 0.0f;
        fyaVar.x = (short) 750;
        fyaVar.y = (short) 750;
        fyaVar.c();
        RectF rectF = pm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.a.a.set(rectF);
        this.a.b.set(rectF);
        this.a.f();
        this.b.reset();
        this.b.addRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, Path.Direction.CW);
    }
}
