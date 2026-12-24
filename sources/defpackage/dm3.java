package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
public final class dm3 {
    public int a;
    public int b;
    public z4c c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static dm3 b(cm3 cm3Var, vp7 vp7Var) {
        ?? obj = new Object();
        obj.a = vp7Var.a;
        obj.b = vp7Var.m;
        String str = vp7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        z4c z4cVar = new z4c(spannableStringBuilder, 10.0f, cn.o());
        z4cVar.q(cm3Var);
        obj.c = z4cVar;
        obj.c.p(fi7.O5(u24.m(spannableStringBuilder, z4cVar.a.getFontMetricsInt(), false, null, 0), vp7Var.c, obj.c.a.getFontMetricsInt(), false));
        obj.c.n(26);
        int M = cn.M(9.32f);
        z4c z4cVar2 = obj.c;
        obj.g = M + ((int) z4cVar2.c);
        z4cVar2.h();
        int[] iArr = l8c.l8;
        int i = iArr[vp7Var.m % iArr.length];
        obj.f = i;
        obj.e = true;
        obj.d = l8c.v0(null, i, false);
        return obj;
    }

    public final void a(Canvas canvas) {
        float f;
        if (this.e) {
            this.d = l8c.v0(null, this.f, false);
        }
        Paint paint = l8c.x0;
        int i = this.d;
        if (l8c.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        paint.setColor(l8c.q1(f, i));
        RectF rectF = cn.P;
        rectF.set(0.0f, 0.0f, this.g, cn.M(14.66f));
        canvas.drawRoundRect(rectF, cn.M(4.0f), cn.M(4.0f), l8c.x0);
        this.c.c(cn.M(4.66f), cn.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
