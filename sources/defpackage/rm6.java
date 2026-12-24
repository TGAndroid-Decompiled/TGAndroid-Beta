package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
public final class rm6 extends LinearLayout {
    public ojb a;
    final Path b;
    public final Paint c;
    public long d;
    public final io e;
    public final um6 f;

    public rm6(um6 um6Var, Context context) {
        super(context);
        this.f = um6Var;
        this.b = new Path();
        this.c = new Paint(1);
        this.d = 0L;
        this.e = new io(this, 0L, 1000L, new LinearInterpolator());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        this.b.rewind();
        RectF rectF = cn.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.b.addRoundRect(rectF, cn.M(13.0f), cn.M(13.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.b);
        um6 um6Var = this.f;
        wm6 wm6Var = um6Var.f;
        if (wm6Var != null) {
            int b = ps5.b(wm6Var.a, wm6Var.b(), 3);
            wm6 wm6Var2 = um6Var.f;
            int b2 = ps5.b(wm6Var2.a, wm6Var2.b(), 5);
            canvas.drawColor(b);
            long j = this.d;
            wm6 wm6Var3 = um6Var.f;
            int i = (j > wm6Var3.b ? 1 : (j == wm6Var3.b ? 0 : -1));
            io ioVar = this.e;
            if (i != 0) {
                ioVar.f(true, wm6Var3.a());
            }
            float f = ioVar.f(false, um6Var.f.a());
            this.d = um6Var.f.b;
            Paint paint = this.c;
            paint.setColor(b2);
            paint.setAlpha(127);
            canvas2 = canvas;
            canvas2.drawRect(getWidth() * f, 0.0f, getWidth(), getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        ojb ojbVar = this.a;
        if (ojbVar == null) {
            ojbVar = new ojb(1, 250);
            this.a = ojbVar;
        }
        ojbVar.f(0, 0, getWidth(), getHeight());
        ojb ojbVar2 = this.a;
        ojbVar2.h = 30.0f;
        ojbVar2.d();
        this.a.b(canvas2, -1, 0.85f);
        invalidate();
        canvas2.restore();
        super.dispatchDraw(canvas2);
    }
}
