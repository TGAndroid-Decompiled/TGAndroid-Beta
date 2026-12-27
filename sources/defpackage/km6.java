package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
public final class km6 extends LinearLayout {
    public hjb a;
    final Path b;
    public final Paint c;
    public long d;
    public final go e;
    public final nm6 f;

    public km6(nm6 nm6Var, Context context) {
        super(context);
        this.f = nm6Var;
        this.b = new Path();
        this.c = new Paint(1);
        this.d = 0L;
        this.e = new go(this, 0L, 1000L, new LinearInterpolator());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        this.b.rewind();
        RectF rectF = an.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.b.addRoundRect(rectF, an.M(13.0f), an.M(13.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.b);
        nm6 nm6Var = this.f;
        pm6 pm6Var = nm6Var.f;
        if (pm6Var != null) {
            int b = gs5.b(pm6Var.a, pm6Var.b(), 3);
            pm6 pm6Var2 = nm6Var.f;
            int b2 = gs5.b(pm6Var2.a, pm6Var2.b(), 5);
            canvas.drawColor(b);
            long j = this.d;
            pm6 pm6Var3 = nm6Var.f;
            int i = (j > pm6Var3.b ? 1 : (j == pm6Var3.b ? 0 : -1));
            go goVar = this.e;
            if (i != 0) {
                goVar.f(true, pm6Var3.a());
            }
            float f = goVar.f(false, nm6Var.f.a());
            this.d = nm6Var.f.b;
            Paint paint = this.c;
            paint.setColor(b2);
            paint.setAlpha(127);
            canvas2 = canvas;
            canvas2.drawRect(getWidth() * f, 0.0f, getWidth(), getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        hjb hjbVar = this.a;
        if (hjbVar == null) {
            hjbVar = new hjb(1, 250);
            this.a = hjbVar;
        }
        hjbVar.f(0, 0, getWidth(), getHeight());
        hjb hjbVar2 = this.a;
        hjbVar2.h = 30.0f;
        hjbVar2.d();
        this.a.b(canvas2, -1, 0.85f);
        invalidate();
        canvas2.restore();
        super.dispatchDraw(canvas2);
    }
}
