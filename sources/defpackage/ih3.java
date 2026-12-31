package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
public final class ih3 {
    public int a;
    public int b;
    public ore c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static ih3 b(hh3 hh3Var, mf7 mf7Var) {
        ?? obj = new Object();
        obj.a = mf7Var.a;
        obj.b = mf7Var.m;
        String str = mf7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        ore oreVar = new ore(spannableStringBuilder, 10.0f, pm.o());
        oreVar.q(hh3Var);
        obj.c = oreVar;
        obj.c.p(z77.Q5(wx3.m(spannableStringBuilder, oreVar.a.getFontMetricsInt(), false, null, 0), mf7Var.c, obj.c.a.getFontMetricsInt(), false));
        obj.c.n(26);
        int M = pm.M(9.32f);
        ore oreVar2 = obj.c;
        obj.g = M + ((int) oreVar2.c);
        oreVar2.h();
        int[] iArr = ave.l8;
        int i = iArr[mf7Var.m % iArr.length];
        obj.f = i;
        obj.e = true;
        obj.d = ave.v0(null, i, false);
        return obj;
    }

    public final void a(Canvas canvas) {
        float f;
        if (this.e) {
            this.d = ave.v0(null, this.f, false);
        }
        Paint paint = ave.x0;
        int i = this.d;
        if (ave.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        paint.setColor(ave.q1(f, i));
        RectF rectF = pm.P;
        rectF.set(0.0f, 0.0f, this.g, pm.M(14.66f));
        canvas.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), ave.x0);
        this.c.c(pm.M(4.66f), pm.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
