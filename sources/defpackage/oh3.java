package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
public final class oh3 {
    public int a;
    public int b;
    public nqb c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static oh3 b(nh3 nh3Var, gg7 gg7Var) {
        ?? obj = new Object();
        obj.a = gg7Var.a;
        obj.b = gg7Var.m;
        String str = gg7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        nqb nqbVar = new nqb(spannableStringBuilder, 10.0f, pl.o());
        nqbVar.q(nh3Var);
        obj.c = nqbVar;
        obj.c.p(u87.C5(tx3.m(spannableStringBuilder, nqbVar.a.getFontMetricsInt(), false, null, 0), gg7Var.c, obj.c.a.getFontMetricsInt(), false));
        obj.c.n(26);
        int M = pl.M(9.32f);
        nqb nqbVar2 = obj.c;
        obj.g = M + ((int) nqbVar2.c);
        nqbVar2.h();
        int[] iArr = wtb.r8;
        int i = iArr[gg7Var.m % iArr.length];
        obj.f = i;
        obj.e = true;
        obj.d = wtb.w0(null, i, false);
        return obj;
    }

    public final void a(Canvas canvas) {
        float f;
        if (this.e) {
            this.d = wtb.w0(null, this.f, false);
        }
        Paint paint = wtb.z0;
        int i = this.d;
        if (wtb.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        paint.setColor(wtb.p1(f, i));
        RectF rectF = pl.P;
        rectF.set(0.0f, 0.0f, this.g, pl.M(14.66f));
        canvas.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), wtb.z0);
        this.c.c(pl.M(4.66f), pl.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
