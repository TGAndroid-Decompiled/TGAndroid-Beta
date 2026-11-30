package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
public final class ma6 extends LinearLayout {
    public m2b a;
    final Path b;
    public final Paint c;
    public long d;
    public final lm e;
    public final pa6 f;

    public ma6(pa6 pa6Var, Context context) {
        super(context);
        this.f = pa6Var;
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
        pa6 pa6Var = this.f;
        ra6 ra6Var = pa6Var.f;
        if (ra6Var != null) {
            int b = ch5.b(ra6Var.a, ra6Var.b(), 3);
            ra6 ra6Var2 = pa6Var.f;
            int b2 = ch5.b(ra6Var2.a, ra6Var2.b(), 5);
            canvas.drawColor(b);
            long j = this.d;
            ra6 ra6Var3 = pa6Var.f;
            int i = (j > ra6Var3.b ? 1 : (j == ra6Var3.b ? 0 : -1));
            lm lmVar = this.e;
            if (i != 0) {
                lmVar.e(true, ra6Var3.a());
            }
            float e = lmVar.e(false, pa6Var.f.a());
            this.d = pa6Var.f.b;
            Paint paint = this.c;
            paint.setColor(b2);
            paint.setAlpha(127);
            canvas2 = canvas;
            canvas2.drawRect(getWidth() * e, 0.0f, getWidth(), getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        m2b m2bVar = this.a;
        if (m2bVar == null) {
            m2bVar = new m2b(1, 250);
            this.a = m2bVar;
        }
        m2bVar.f(0, 0, getWidth(), getHeight());
        m2b m2bVar2 = this.a;
        m2bVar2.h = 30.0f;
        m2bVar2.d();
        this.a.b(canvas2, -1, 0.85f);
        invalidate();
        canvas2.restore();
        super.dispatchDraw(canvas2);
    }
}
