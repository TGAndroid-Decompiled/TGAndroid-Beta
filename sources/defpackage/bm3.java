package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
public final class bm3 {
    public int a;
    public int b;
    public t3c c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static bm3 b(am3 am3Var, ip7 ip7Var) {
        ?? obj = new Object();
        obj.a = ip7Var.a;
        obj.b = ip7Var.m;
        String str = ip7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        t3c t3cVar = new t3c(spannableStringBuilder, 10.0f, cn.o());
        t3cVar.q(am3Var);
        obj.c = t3cVar;
        obj.c.p(qh7.O5(s24.m(spannableStringBuilder, t3cVar.a.getFontMetricsInt(), false, null, 0), ip7Var.c, obj.c.a.getFontMetricsInt(), false));
        obj.c.n(26);
        int M = cn.M(9.32f);
        t3c t3cVar2 = obj.c;
        obj.g = M + ((int) t3cVar2.c);
        t3cVar2.h();
        int[] iArr = d7c.l8;
        int i = iArr[ip7Var.m % iArr.length];
        obj.f = i;
        obj.e = true;
        obj.d = d7c.v0(null, i, false);
        return obj;
    }

    public final void a(Canvas canvas) {
        float f;
        if (this.e) {
            this.d = d7c.v0(null, this.f, false);
        }
        Paint paint = d7c.x0;
        int i = this.d;
        if (d7c.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        paint.setColor(d7c.q1(f, i));
        RectF rectF = cn.P;
        rectF.set(0.0f, 0.0f, this.g, cn.M(14.66f));
        canvas.drawRoundRect(rectF, cn.M(4.0f), cn.M(4.0f), d7c.x0);
        this.c.c(cn.M(4.66f), cn.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
