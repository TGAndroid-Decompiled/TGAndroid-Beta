package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
public final class ud6 extends LinearLayout {
    public e7b a;
    final Path b;
    public final Paint c;
    public long d;
    public final um e;
    public final xd6 f;

    public ud6(xd6 xd6Var, Context context) {
        super(context);
        this.f = xd6Var;
        this.b = new Path();
        this.c = new Paint(1);
        this.d = 0L;
        this.e = new um(this, 0L, 1000L, new LinearInterpolator());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        this.b.rewind();
        RectF rectF = pl.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.b.addRoundRect(rectF, pl.M(13.0f), pl.M(13.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.b);
        xd6 xd6Var = this.f;
        zd6 zd6Var = xd6Var.f;
        if (zd6Var != null) {
            int b = hk5.b(zd6Var.a, zd6Var.b(), 3);
            zd6 zd6Var2 = xd6Var.f;
            int b2 = hk5.b(zd6Var2.a, zd6Var2.b(), 5);
            canvas.drawColor(b);
            long j = this.d;
            zd6 zd6Var3 = xd6Var.f;
            int i = (j > zd6Var3.b ? 1 : (j == zd6Var3.b ? 0 : -1));
            um umVar = this.e;
            if (i != 0) {
                umVar.e(true, zd6Var3.a());
            }
            float e = umVar.e(false, xd6Var.f.a());
            this.d = xd6Var.f.b;
            Paint paint = this.c;
            paint.setColor(b2);
            paint.setAlpha(127);
            canvas2 = canvas;
            canvas2.drawRect(getWidth() * e, 0.0f, getWidth(), getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        e7b e7bVar = this.a;
        if (e7bVar == null) {
            e7bVar = new e7b(1, 250);
            this.a = e7bVar;
        }
        e7bVar.f(0, 0, getWidth(), getHeight());
        e7b e7bVar2 = this.a;
        e7bVar2.h = 30.0f;
        e7bVar2.d();
        this.a.b(canvas2, -1, 0.85f);
        invalidate();
        canvas2.restore();
        super.dispatchDraw(canvas2);
    }
}
