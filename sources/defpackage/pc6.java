package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
public final class pc6 extends LinearLayout {
    public w4b a;
    final Path b;
    public final Paint c;
    public long d;
    public final lm e;
    public final sc6 f;

    public pc6(sc6 sc6Var, Context context) {
        super(context);
        this.f = sc6Var;
        this.b = new Path();
        this.c = new Paint(1);
        this.d = 0L;
        this.e = new lm(this, 0L, 1000L, new LinearInterpolator());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        this.b.rewind();
        RectF rectF = gl.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.b.addRoundRect(rectF, gl.M(13.0f), gl.M(13.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.b);
        sc6 sc6Var = this.f;
        uc6 uc6Var = sc6Var.f;
        if (uc6Var != null) {
            int b = ej5.b(uc6Var.a, uc6Var.b(), 3);
            uc6 uc6Var2 = sc6Var.f;
            int b2 = ej5.b(uc6Var2.a, uc6Var2.b(), 5);
            canvas.drawColor(b);
            long j = this.d;
            uc6 uc6Var3 = sc6Var.f;
            int i = (j > uc6Var3.b ? 1 : (j == uc6Var3.b ? 0 : -1));
            lm lmVar = this.e;
            if (i != 0) {
                lmVar.e(true, uc6Var3.a());
            }
            float e = lmVar.e(false, sc6Var.f.a());
            this.d = sc6Var.f.b;
            Paint paint = this.c;
            paint.setColor(b2);
            paint.setAlpha(127);
            canvas2 = canvas;
            canvas2.drawRect(getWidth() * e, 0.0f, getWidth(), getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        w4b w4bVar = this.a;
        if (w4bVar == null) {
            w4bVar = new w4b(1, 250);
            this.a = w4bVar;
        }
        w4bVar.f(0, 0, getWidth(), getHeight());
        w4b w4bVar2 = this.a;
        w4bVar2.h = 30.0f;
        w4bVar2.d();
        this.a.b(canvas2, -1, 0.85f);
        invalidate();
        canvas2.restore();
        super.dispatchDraw(canvas2);
    }
}
