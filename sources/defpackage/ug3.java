package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
public final class ug3 {
    public int a;
    public int b;
    public spb c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static ug3 b(tg3 tg3Var, lf7 lf7Var) {
        ?? obj = new Object();
        obj.a = lf7Var.a;
        obj.b = lf7Var.m;
        String str = lf7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        spb spbVar = new spb(spannableStringBuilder, 10.0f, gl.o());
        spbVar.q(tg3Var);
        obj.c = spbVar;
        obj.c.p(a87.A5(zw3.m(spannableStringBuilder, spbVar.a.getFontMetricsInt(), false, null, 0), lf7Var.c, obj.c.a.getFontMetricsInt(), false));
        obj.c.n(26);
        int M = gl.M(9.32f);
        spb spbVar2 = obj.c;
        obj.g = M + ((int) spbVar2.c);
        spbVar2.h();
        int[] iArr = ctb.r8;
        int i = iArr[lf7Var.m % iArr.length];
        obj.f = i;
        obj.e = true;
        obj.d = ctb.w0(null, i, false);
        return obj;
    }

    public final void a(Canvas canvas) {
        float f;
        if (this.e) {
            this.d = ctb.w0(null, this.f, false);
        }
        Paint paint = ctb.z0;
        int i = this.d;
        if (ctb.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        paint.setColor(ctb.p1(f, i));
        RectF rectF = gl.P;
        rectF.set(0.0f, 0.0f, this.g, gl.M(14.66f));
        canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), ctb.z0);
        this.c.c(gl.M(4.66f), gl.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
