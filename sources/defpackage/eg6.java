package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
public final class eg6 extends LinearLayout {
    public d8b a;
    final Path b;
    public final Paint c;
    public long d;
    public final sn e;
    public final hg6 f;

    public eg6(hg6 hg6Var, Context context) {
        super(context);
        this.f = hg6Var;
        this.b = new Path();
        this.c = new Paint(1);
        this.d = 0L;
        this.e = new sn(this, 0L, 1000L, new LinearInterpolator());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        this.b.rewind();
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.b.addRoundRect(rectF, nm.M(13.0f), nm.M(13.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.b);
        hg6 hg6Var = this.f;
        jg6 jg6Var = hg6Var.f;
        if (jg6Var != null) {
            int b = rm5.b(jg6Var.a, jg6Var.b(), 3);
            jg6 jg6Var2 = hg6Var.f;
            int b2 = rm5.b(jg6Var2.a, jg6Var2.b(), 5);
            canvas.drawColor(b);
            long j = this.d;
            jg6 jg6Var3 = hg6Var.f;
            int i = (j > jg6Var3.b ? 1 : (j == jg6Var3.b ? 0 : -1));
            sn snVar = this.e;
            if (i != 0) {
                snVar.f(true, jg6Var3.a());
            }
            float f = snVar.f(false, hg6Var.f.a());
            this.d = hg6Var.f.b;
            Paint paint = this.c;
            paint.setColor(b2);
            paint.setAlpha(127);
            canvas2 = canvas;
            canvas2.drawRect(getWidth() * f, 0.0f, getWidth(), getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        d8b d8bVar = this.a;
        if (d8bVar == null) {
            d8bVar = new d8b(1, 250);
            this.a = d8bVar;
        }
        d8bVar.f(0, 0, getWidth(), getHeight());
        d8b d8bVar2 = this.a;
        d8bVar2.h = 30.0f;
        d8bVar2.d();
        this.a.b(canvas2, -1, 0.85f);
        invalidate();
        canvas2.restore();
        super.dispatchDraw(canvas2);
    }
}
