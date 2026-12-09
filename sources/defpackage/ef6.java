package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
public final class ef6 extends LinearLayout {
    public j8b a;
    final Path b;
    public final Paint c;
    public long d;
    public final gn e;
    public final hf6 f;

    public ef6(hf6 hf6Var, Context context) {
        super(context);
        this.f = hf6Var;
        this.b = new Path();
        this.c = new Paint(1);
        this.d = 0L;
        this.e = new gn(this, 0L, 1000L, new LinearInterpolator());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        this.b.rewind();
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.b.addRoundRect(rectF, bm.M(13.0f), bm.M(13.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.b);
        hf6 hf6Var = this.f;
        jf6 jf6Var = hf6Var.f;
        if (jf6Var != null) {
            int b = rl5.b(jf6Var.a, jf6Var.b(), 3);
            jf6 jf6Var2 = hf6Var.f;
            int b2 = rl5.b(jf6Var2.a, jf6Var2.b(), 5);
            canvas.drawColor(b);
            long j = this.d;
            jf6 jf6Var3 = hf6Var.f;
            int i = (j > jf6Var3.b ? 1 : (j == jf6Var3.b ? 0 : -1));
            gn gnVar = this.e;
            if (i != 0) {
                gnVar.e(true, jf6Var3.a());
            }
            float e = gnVar.e(false, hf6Var.f.a());
            this.d = hf6Var.f.b;
            Paint paint = this.c;
            paint.setColor(b2);
            paint.setAlpha(127);
            canvas2 = canvas;
            canvas2.drawRect(getWidth() * e, 0.0f, getWidth(), getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        j8b j8bVar = this.a;
        if (j8bVar == null) {
            j8bVar = new j8b(1, 250);
            this.a = j8bVar;
        }
        j8bVar.f(0, 0, getWidth(), getHeight());
        j8b j8bVar2 = this.a;
        j8bVar2.h = 30.0f;
        j8bVar2.d();
        this.a.b(canvas2, -1, 0.85f);
        invalidate();
        canvas2.restore();
        super.dispatchDraw(canvas2);
    }
}
