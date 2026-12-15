package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
public final class bg6 extends LinearLayout {
    public u9b a;
    final Path b;
    public final Paint c;
    public long d;
    public final gn e;
    public final eg6 f;

    public bg6(eg6 eg6Var, Context context) {
        super(context);
        this.f = eg6Var;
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
        eg6 eg6Var = this.f;
        gg6 gg6Var = eg6Var.f;
        if (gg6Var != null) {
            int b = nm5.b(gg6Var.a, gg6Var.b(), 3);
            gg6 gg6Var2 = eg6Var.f;
            int b2 = nm5.b(gg6Var2.a, gg6Var2.b(), 5);
            canvas.drawColor(b);
            long j = this.d;
            gg6 gg6Var3 = eg6Var.f;
            int i = (j > gg6Var3.b ? 1 : (j == gg6Var3.b ? 0 : -1));
            gn gnVar = this.e;
            if (i != 0) {
                gnVar.e(true, gg6Var3.a());
            }
            float e = gnVar.e(false, eg6Var.f.a());
            this.d = eg6Var.f.b;
            Paint paint = this.c;
            paint.setColor(b2);
            paint.setAlpha(127);
            canvas2 = canvas;
            canvas2.drawRect(getWidth() * e, 0.0f, getWidth(), getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        u9b u9bVar = this.a;
        if (u9bVar == null) {
            u9bVar = new u9b(1, 250);
            this.a = u9bVar;
        }
        u9bVar.f(0, 0, getWidth(), getHeight());
        u9b u9bVar2 = this.a;
        u9bVar2.h = 30.0f;
        u9bVar2.d();
        this.a.b(canvas2, -1, 0.85f);
        invalidate();
        canvas2.restore();
        super.dispatchDraw(canvas2);
    }
}
