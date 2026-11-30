package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
public final class bg3 {
    public int a;
    public int b;
    public mob c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static bg3 b(ag3 ag3Var, ke7 ke7Var) {
        ?? obj = new Object();
        obj.a = ke7Var.a;
        obj.b = ke7Var.m;
        String str = ke7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        mob mobVar = new mob(spannableStringBuilder, 10.0f, hl.o());
        mobVar.q(ag3Var);
        obj.c = mobVar;
        obj.c.p(a77.A5(bw3.m(spannableStringBuilder, mobVar.a.getFontMetricsInt(), false, null, 0), ke7Var.c, obj.c.a.getFontMetricsInt(), false));
        obj.c.n(26);
        int M = hl.M(9.32f);
        mob mobVar2 = obj.c;
        obj.g = M + ((int) mobVar2.c);
        mobVar2.h();
        int[] iArr = xrb.r8;
        int i = iArr[ke7Var.m % iArr.length];
        obj.f = i;
        obj.e = true;
        obj.d = xrb.w0(null, i, false);
        return obj;
    }

    public final void a(Canvas canvas) {
        float f;
        if (this.e) {
            this.d = xrb.w0(null, this.f, false);
        }
        Paint paint = xrb.z0;
        int i = this.d;
        if (xrb.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        paint.setColor(xrb.p1(f, i));
        RectF rectF = hl.P;
        rectF.set(0.0f, 0.0f, this.g, hl.M(14.66f));
        canvas.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), xrb.z0);
        this.c.c(hl.M(4.66f), hl.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
