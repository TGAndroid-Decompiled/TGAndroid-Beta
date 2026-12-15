package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
public final class li3 {
    public int a;
    public int b;
    public vub c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static li3 b(ki3 ki3Var, ri7 ri7Var) {
        ?? obj = new Object();
        obj.a = ri7Var.a;
        obj.b = ri7Var.m;
        String str = ri7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        vub vubVar = new vub(spannableStringBuilder, 10.0f, bm.o());
        vubVar.q(ki3Var);
        obj.c = vubVar;
        obj.c.p(bb7.E5(ry3.m(spannableStringBuilder, vubVar.a.getFontMetricsInt(), false, null, 0), ri7Var.c, obj.c.a.getFontMetricsInt(), false));
        obj.c.n(26);
        int M = bm.M(9.32f);
        vub vubVar2 = obj.c;
        obj.g = M + ((int) vubVar2.c);
        vubVar2.h();
        int[] iArr = eyb.l8;
        int i = iArr[ri7Var.m % iArr.length];
        obj.f = i;
        obj.e = true;
        obj.d = eyb.v0(null, i, false);
        return obj;
    }

    public final void a(Canvas canvas) {
        float f;
        if (this.e) {
            this.d = eyb.v0(null, this.f, false);
        }
        Paint paint = eyb.x0;
        int i = this.d;
        if (eyb.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        paint.setColor(eyb.p1(f, i));
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, this.g, bm.M(14.66f));
        canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), eyb.x0);
        this.c.c(bm.M(4.66f), bm.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
