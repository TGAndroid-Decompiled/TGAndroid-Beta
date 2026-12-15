package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
public final class ki3 {
    public int a;
    public int b;
    public mub c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static ki3 b(ji3 ji3Var, ni7 ni7Var) {
        ?? obj = new Object();
        obj.a = ni7Var.a;
        obj.b = ni7Var.m;
        String str = ni7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        mub mubVar = new mub(spannableStringBuilder, 10.0f, bm.o());
        mubVar.q(ji3Var);
        obj.c = mubVar;
        obj.c.p(xa7.E5(oy3.m(spannableStringBuilder, mubVar.a.getFontMetricsInt(), false, null, 0), ni7Var.c, obj.c.a.getFontMetricsInt(), false));
        obj.c.n(26);
        int M = bm.M(9.32f);
        mub mubVar2 = obj.c;
        obj.g = M + ((int) mubVar2.c);
        mubVar2.h();
        int[] iArr = vxb.l8;
        int i = iArr[ni7Var.m % iArr.length];
        obj.f = i;
        obj.e = true;
        obj.d = vxb.v0(null, i, false);
        return obj;
    }

    public final void a(Canvas canvas) {
        float f;
        if (this.e) {
            this.d = vxb.v0(null, this.f, false);
        }
        Paint paint = vxb.x0;
        int i = this.d;
        if (vxb.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        paint.setColor(vxb.p1(f, i));
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, this.g, bm.M(14.66f));
        canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), vxb.x0);
        this.c.c(bm.M(4.66f), bm.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
