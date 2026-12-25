package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
public final class om6 extends LinearLayout {
    public pib a;
    final Path b;
    public final Paint c;
    public long d;
    public final io e;
    public final rm6 f;

    public om6(rm6 rm6Var, Context context) {
        super(context);
        this.f = rm6Var;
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
        rm6 rm6Var = this.f;
        tm6 tm6Var = rm6Var.f;
        if (tm6Var != null) {
            int b = ls5.b(tm6Var.a, tm6Var.b(), 3);
            tm6 tm6Var2 = rm6Var.f;
            int b2 = ls5.b(tm6Var2.a, tm6Var2.b(), 5);
            canvas.drawColor(b);
            long j = this.d;
            tm6 tm6Var3 = rm6Var.f;
            int i = (j > tm6Var3.b ? 1 : (j == tm6Var3.b ? 0 : -1));
            io ioVar = this.e;
            if (i != 0) {
                ioVar.f(true, tm6Var3.a());
            }
            float f = ioVar.f(false, rm6Var.f.a());
            this.d = rm6Var.f.b;
            Paint paint = this.c;
            paint.setColor(b2);
            paint.setAlpha(127);
            canvas2 = canvas;
            canvas2.drawRect(getWidth() * f, 0.0f, getWidth(), getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        pib pibVar = this.a;
        if (pibVar == null) {
            pibVar = new pib(1, 250);
            this.a = pibVar;
        }
        pibVar.f(0, 0, getWidth(), getHeight());
        pib pibVar2 = this.a;
        pibVar2.h = 30.0f;
        pibVar2.d();
        this.a.b(canvas2, -1, 0.85f);
        invalidate();
        canvas2.restore();
        super.dispatchDraw(canvas2);
    }
}
