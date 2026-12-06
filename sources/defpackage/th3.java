package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
public final class th3 {
    public int a;
    public int b;
    public hsb c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static th3 b(sh3 sh3Var, wg7 wg7Var) {
        ?? obj = new Object();
        obj.a = wg7Var.a;
        obj.b = wg7Var.m;
        String str = wg7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        hsb hsbVar = new hsb(spannableStringBuilder, 10.0f, ul.o());
        hsbVar.q(sh3Var);
        obj.c = hsbVar;
        obj.c.p(k97.C5(yx3.m(spannableStringBuilder, hsbVar.a.getFontMetricsInt(), false, null, 0), wg7Var.c, obj.c.a.getFontMetricsInt(), false));
        obj.c.n(26);
        int M = ul.M(9.32f);
        hsb hsbVar2 = obj.c;
        obj.g = M + ((int) hsbVar2.c);
        hsbVar2.h();
        int[] iArr = svb.r8;
        int i = iArr[wg7Var.m % iArr.length];
        obj.f = i;
        obj.e = true;
        obj.d = svb.x0(null, i, false);
        return obj;
    }

    public final void a(Canvas canvas) {
        float f;
        if (this.e) {
            this.d = svb.x0(null, this.f, false);
        }
        Paint paint = svb.z0;
        int i = this.d;
        if (svb.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        paint.setColor(svb.r1(f, i));
        RectF rectF = ul.P;
        rectF.set(0.0f, 0.0f, this.g, ul.M(14.66f));
        canvas.drawRoundRect(rectF, ul.M(4.0f), ul.M(4.0f), svb.z0);
        this.c.c(ul.M(4.66f), ul.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
