package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
public final class nh3 {
    public int a;
    public int b;
    public asb c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static nh3 b(mh3 mh3Var, qg7 qg7Var) {
        ?? obj = new Object();
        obj.a = qg7Var.a;
        obj.b = qg7Var.m;
        String str = qg7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        asb asbVar = new asb(spannableStringBuilder, 10.0f, pl.o());
        asbVar.q(mh3Var);
        obj.c = asbVar;
        obj.c.p(e97.C5(ux3.m(spannableStringBuilder, asbVar.a.getFontMetricsInt(), false, null, 0), qg7Var.c, obj.c.a.getFontMetricsInt(), false));
        obj.c.n(26);
        int M = pl.M(9.32f);
        asb asbVar2 = obj.c;
        obj.g = M + ((int) asbVar2.c);
        asbVar2.h();
        int[] iArr = lvb.r8;
        int i = iArr[qg7Var.m % iArr.length];
        obj.f = i;
        obj.e = true;
        obj.d = lvb.w0(null, i, false);
        return obj;
    }

    public final void a(Canvas canvas) {
        float f;
        if (this.e) {
            this.d = lvb.w0(null, this.f, false);
        }
        Paint paint = lvb.z0;
        int i = this.d;
        if (lvb.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        paint.setColor(lvb.p1(f, i));
        RectF rectF = pl.P;
        rectF.set(0.0f, 0.0f, this.g, pl.M(14.66f));
        canvas.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), lvb.z0);
        this.c.c(pl.M(4.66f), pl.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
