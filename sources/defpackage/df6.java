package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
public final class df6 extends LinearLayout {
    public e8b a;
    final Path b;
    public final Paint c;
    public long d;
    public final fn e;
    public final gf6 f;

    public df6(gf6 gf6Var, Context context) {
        super(context);
        this.f = gf6Var;
        this.b = new Path();
        this.c = new Paint(1);
        this.d = 0L;
        this.e = new fn(this, 0L, 1000L, new LinearInterpolator());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        this.b.rewind();
        RectF rectF = am.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.b.addRoundRect(rectF, am.M(13.0f), am.M(13.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.b);
        gf6 gf6Var = this.f;
        if6 if6Var = gf6Var.f;
        if (if6Var != null) {
            int b = ql5.b(if6Var.a, if6Var.b(), 3);
            if6 if6Var2 = gf6Var.f;
            int b2 = ql5.b(if6Var2.a, if6Var2.b(), 5);
            canvas.drawColor(b);
            long j = this.d;
            if6 if6Var3 = gf6Var.f;
            int i = (j > if6Var3.b ? 1 : (j == if6Var3.b ? 0 : -1));
            fn fnVar = this.e;
            if (i != 0) {
                fnVar.e(true, if6Var3.a());
            }
            float e = fnVar.e(false, gf6Var.f.a());
            this.d = gf6Var.f.b;
            Paint paint = this.c;
            paint.setColor(b2);
            paint.setAlpha(127);
            canvas2 = canvas;
            canvas2.drawRect(getWidth() * e, 0.0f, getWidth(), getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        e8b e8bVar = this.a;
        if (e8bVar == null) {
            e8bVar = new e8b(1, 250);
            this.a = e8bVar;
        }
        e8bVar.f(0, 0, getWidth(), getHeight());
        e8b e8bVar2 = this.a;
        e8bVar2.h = 30.0f;
        e8bVar2.d();
        this.a.b(canvas2, -1, 0.85f);
        invalidate();
        canvas2.restore();
        super.dispatchDraw(canvas2);
    }
}
