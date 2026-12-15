package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
public final class li3 {
    public int a;
    public int b;
    public tub c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static li3 b(ki3 ki3Var, qi7 qi7Var) {
        ?? obj = new Object();
        obj.a = qi7Var.a;
        obj.b = qi7Var.m;
        String str = qi7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        tub tubVar = new tub(spannableStringBuilder, 10.0f, bm.o());
        tubVar.q(ki3Var);
        obj.c = tubVar;
        obj.c.p(ab7.E5(qy3.m(spannableStringBuilder, tubVar.a.getFontMetricsInt(), false, null, 0), qi7Var.c, obj.c.a.getFontMetricsInt(), false));
        obj.c.n(26);
        int M = bm.M(9.32f);
        tub tubVar2 = obj.c;
        obj.g = M + ((int) tubVar2.c);
        tubVar2.h();
        int[] iArr = cyb.l8;
        int i = iArr[qi7Var.m % iArr.length];
        obj.f = i;
        obj.e = true;
        obj.d = cyb.v0(null, i, false);
        return obj;
    }

    public final void a(Canvas canvas) {
        float f;
        if (this.e) {
            this.d = cyb.v0(null, this.f, false);
        }
        Paint paint = cyb.x0;
        int i = this.d;
        if (cyb.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        paint.setColor(cyb.p1(f, i));
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, this.g, bm.M(14.66f));
        canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), cyb.x0);
        this.c.c(bm.M(4.66f), bm.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
