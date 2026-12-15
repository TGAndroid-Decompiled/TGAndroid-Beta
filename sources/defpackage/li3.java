package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
public final class li3 {
    public int a;
    public int b;
    public xub c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static li3 b(ki3 ki3Var, ti7 ti7Var) {
        ?? obj = new Object();
        obj.a = ti7Var.a;
        obj.b = ti7Var.m;
        String str = ti7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        xub xubVar = new xub(spannableStringBuilder, 10.0f, bm.o());
        xubVar.q(ki3Var);
        obj.c = xubVar;
        obj.c.p(db7.E5(ry3.m(spannableStringBuilder, xubVar.a.getFontMetricsInt(), false, null, 0), ti7Var.c, obj.c.a.getFontMetricsInt(), false));
        obj.c.n(26);
        int M = bm.M(9.32f);
        xub xubVar2 = obj.c;
        obj.g = M + ((int) xubVar2.c);
        xubVar2.h();
        int[] iArr = gyb.l8;
        int i = iArr[ti7Var.m % iArr.length];
        obj.f = i;
        obj.e = true;
        obj.d = gyb.v0(null, i, false);
        return obj;
    }

    public final void a(Canvas canvas) {
        float f;
        if (this.e) {
            this.d = gyb.v0(null, this.f, false);
        }
        Paint paint = gyb.x0;
        int i = this.d;
        if (gyb.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        paint.setColor(gyb.p1(f, i));
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, this.g, bm.M(14.66f));
        canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), gyb.x0);
        this.c.c(bm.M(4.66f), bm.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
