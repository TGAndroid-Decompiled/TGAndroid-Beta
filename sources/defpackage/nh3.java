package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
public final class nh3 {
    public int a;
    public int b;
    public nqb c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static nh3 b(mh3 mh3Var, fg7 fg7Var) {
        ?? obj = new Object();
        obj.a = fg7Var.a;
        obj.b = fg7Var.m;
        String str = fg7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        nqb nqbVar = new nqb(spannableStringBuilder, 10.0f, ol.o());
        nqbVar.q(mh3Var);
        obj.c = nqbVar;
        obj.c.p(t87.B5(sx3.m(spannableStringBuilder, nqbVar.a.getFontMetricsInt(), false, null, 0), fg7Var.c, obj.c.a.getFontMetricsInt(), false));
        obj.c.n(26);
        int M = ol.M(9.32f);
        nqb nqbVar2 = obj.c;
        obj.g = M + ((int) nqbVar2.c);
        nqbVar2.h();
        int[] iArr = xtb.r8;
        int i = iArr[fg7Var.m % iArr.length];
        obj.f = i;
        obj.e = true;
        obj.d = xtb.w0(null, i, false);
        return obj;
    }

    public final void a(Canvas canvas) {
        float f;
        if (this.e) {
            this.d = xtb.w0(null, this.f, false);
        }
        Paint paint = xtb.z0;
        int i = this.d;
        if (xtb.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        paint.setColor(xtb.p1(f, i));
        RectF rectF = ol.P;
        rectF.set(0.0f, 0.0f, this.g, ol.M(14.66f));
        canvas.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), xtb.z0);
        this.c.c(ol.M(4.66f), ol.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
