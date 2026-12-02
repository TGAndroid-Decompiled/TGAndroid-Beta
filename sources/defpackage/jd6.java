package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
public final class jd6 extends LinearLayout {
    public q5b a;
    final Path b;
    public final Paint c;
    public long d;
    public final tm e;
    public final md6 f;

    public jd6(md6 md6Var, Context context) {
        super(context);
        this.f = md6Var;
        this.b = new Path();
        this.c = new Paint(1);
        this.d = 0L;
        this.e = new tm(this, 0L, 1000L, new LinearInterpolator());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        this.b.rewind();
        RectF rectF = ol.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.b.addRoundRect(rectF, ol.M(13.0f), ol.M(13.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.b);
        md6 md6Var = this.f;
        od6 od6Var = md6Var.f;
        if (od6Var != null) {
            int b = yj5.b(od6Var.a, od6Var.b(), 3);
            od6 od6Var2 = md6Var.f;
            int b2 = yj5.b(od6Var2.a, od6Var2.b(), 5);
            canvas.drawColor(b);
            long j = this.d;
            od6 od6Var3 = md6Var.f;
            int i = (j > od6Var3.b ? 1 : (j == od6Var3.b ? 0 : -1));
            tm tmVar = this.e;
            if (i != 0) {
                tmVar.e(true, od6Var3.a());
            }
            float e = tmVar.e(false, md6Var.f.a());
            this.d = md6Var.f.b;
            Paint paint = this.c;
            paint.setColor(b2);
            paint.setAlpha(127);
            canvas2 = canvas;
            canvas2.drawRect(getWidth() * e, 0.0f, getWidth(), getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        q5b q5bVar = this.a;
        if (q5bVar == null) {
            q5bVar = new q5b(1, 250);
            this.a = q5bVar;
        }
        q5bVar.f(0, 0, getWidth(), getHeight());
        q5b q5bVar2 = this.a;
        q5bVar2.h = 30.0f;
        q5bVar2.d();
        this.a.b(canvas2, -1, 0.85f);
        invalidate();
        canvas2.restore();
        super.dispatchDraw(canvas2);
    }
}
