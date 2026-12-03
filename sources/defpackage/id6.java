package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
public final class id6 extends LinearLayout {
    public p5b a;
    final Path b;
    public final Paint c;
    public long d;
    public final tm e;
    public final ld6 f;

    public id6(ld6 ld6Var, Context context) {
        super(context);
        this.f = ld6Var;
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
        ld6 ld6Var = this.f;
        nd6 nd6Var = ld6Var.f;
        if (nd6Var != null) {
            int b = xj5.b(nd6Var.a, nd6Var.b(), 3);
            nd6 nd6Var2 = ld6Var.f;
            int b2 = xj5.b(nd6Var2.a, nd6Var2.b(), 5);
            canvas.drawColor(b);
            long j = this.d;
            nd6 nd6Var3 = ld6Var.f;
            int i = (j > nd6Var3.b ? 1 : (j == nd6Var3.b ? 0 : -1));
            tm tmVar = this.e;
            if (i != 0) {
                tmVar.e(true, nd6Var3.a());
            }
            float e = tmVar.e(false, ld6Var.f.a());
            this.d = ld6Var.f.b;
            Paint paint = this.c;
            paint.setColor(b2);
            paint.setAlpha(127);
            canvas2 = canvas;
            canvas2.drawRect(getWidth() * e, 0.0f, getWidth(), getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        p5b p5bVar = this.a;
        if (p5bVar == null) {
            p5bVar = new p5b(1, 250);
            this.a = p5bVar;
        }
        p5bVar.f(0, 0, getWidth(), getHeight());
        p5b p5bVar2 = this.a;
        p5bVar2.h = 30.0f;
        p5bVar2.d();
        this.a.b(canvas2, -1, 0.85f);
        invalidate();
        canvas2.restore();
        super.dispatchDraw(canvas2);
    }
}
