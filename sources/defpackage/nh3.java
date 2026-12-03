package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
public final class nh3 {
    public int a;
    public int b;
    public mqb c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static nh3 b(mh3 mh3Var, eg7 eg7Var) {
        ?? obj = new Object();
        obj.a = eg7Var.a;
        obj.b = eg7Var.m;
        String str = eg7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        mqb mqbVar = new mqb(spannableStringBuilder, 10.0f, ol.o());
        mqbVar.q(mh3Var);
        obj.c = mqbVar;
        obj.c.p(s87.B5(sx3.m(spannableStringBuilder, mqbVar.a.getFontMetricsInt(), false, null, 0), eg7Var.c, obj.c.a.getFontMetricsInt(), false));
        obj.c.n(26);
        int M = ol.M(9.32f);
        mqb mqbVar2 = obj.c;
        obj.g = M + ((int) mqbVar2.c);
        mqbVar2.h();
        int[] iArr = wtb.r8;
        int i = iArr[eg7Var.m % iArr.length];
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
        RectF rectF = ol.P;
        rectF.set(0.0f, 0.0f, this.g, ol.M(14.66f));
        canvas.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), wtb.z0);
        this.c.c(ol.M(4.66f), ol.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
