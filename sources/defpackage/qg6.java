package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
public final class qg6 extends LinearLayout {
    public qbb a;
    final Path b;
    public final Paint c;
    public long d;
    public final gn e;
    public final tg6 f;

    public qg6(tg6 tg6Var, Context context) {
        super(context);
        this.f = tg6Var;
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
        tg6 tg6Var = this.f;
        vg6 vg6Var = tg6Var.f;
        if (vg6Var != null) {
            int b = bn5.b(vg6Var.a, vg6Var.b(), 3);
            vg6 vg6Var2 = tg6Var.f;
            int b2 = bn5.b(vg6Var2.a, vg6Var2.b(), 5);
            canvas.drawColor(b);
            long j = this.d;
            vg6 vg6Var3 = tg6Var.f;
            int i = (j > vg6Var3.b ? 1 : (j == vg6Var3.b ? 0 : -1));
            gn gnVar = this.e;
            if (i != 0) {
                gnVar.f(true, vg6Var3.a());
            }
            float f = gnVar.f(false, tg6Var.f.a());
            this.d = tg6Var.f.b;
            Paint paint = this.c;
            paint.setColor(b2);
            paint.setAlpha(127);
            canvas2 = canvas;
            canvas2.drawRect(getWidth() * f, 0.0f, getWidth(), getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        qbb qbbVar = this.a;
        if (qbbVar == null) {
            qbbVar = new qbb(1, 250);
            this.a = qbbVar;
        }
        qbbVar.f(0, 0, getWidth(), getHeight());
        qbb qbbVar2 = this.a;
        qbbVar2.h = 30.0f;
        qbbVar2.d();
        this.a.b(canvas2, -1, 0.85f);
        invalidate();
        canvas2.restore();
        super.dispatchDraw(canvas2);
    }
}
