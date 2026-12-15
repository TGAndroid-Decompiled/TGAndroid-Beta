package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
public final class cg6 extends LinearLayout {
    public v9b a;
    final Path b;
    public final Paint c;
    public long d;
    public final gn e;
    public final fg6 f;

    public cg6(fg6 fg6Var, Context context) {
        super(context);
        this.f = fg6Var;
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
        fg6 fg6Var = this.f;
        hg6 hg6Var = fg6Var.f;
        if (hg6Var != null) {
            int b = om5.b(hg6Var.a, hg6Var.b(), 3);
            hg6 hg6Var2 = fg6Var.f;
            int b2 = om5.b(hg6Var2.a, hg6Var2.b(), 5);
            canvas.drawColor(b);
            long j = this.d;
            hg6 hg6Var3 = fg6Var.f;
            int i = (j > hg6Var3.b ? 1 : (j == hg6Var3.b ? 0 : -1));
            gn gnVar = this.e;
            if (i != 0) {
                gnVar.e(true, hg6Var3.a());
            }
            float e = gnVar.e(false, fg6Var.f.a());
            this.d = fg6Var.f.b;
            Paint paint = this.c;
            paint.setColor(b2);
            paint.setAlpha(127);
            canvas2 = canvas;
            canvas2.drawRect(getWidth() * e, 0.0f, getWidth(), getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        v9b v9bVar = this.a;
        if (v9bVar == null) {
            v9bVar = new v9b(1, 250);
            this.a = v9bVar;
        }
        v9bVar.f(0, 0, getWidth(), getHeight());
        v9b v9bVar2 = this.a;
        v9bVar2.h = 30.0f;
        v9bVar2.d();
        this.a.b(canvas2, -1, 0.85f);
        invalidate();
        canvas2.restore();
        super.dispatchDraw(canvas2);
    }
}
