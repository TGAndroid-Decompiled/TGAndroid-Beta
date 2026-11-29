package defpackage;

import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
public final class cd1 {
    public final int a;
    public final Drawable b;
    public final v51 c;
    public final mn d;
    public final mn e;
    public final RectF f;
    public String g;
    public qnb h;
    public qnb i;
    public float j;
    public boolean k;
    public final dd1 l;

    public cd1(dd1 dd1Var, int i) {
        int i2;
        this.l = dd1Var;
        this.c = new v51(dd1Var);
        r53 r53Var = r53.h;
        this.d = new mn(dd1Var, 0L, 260L, r53Var);
        this.e = new mn(dd1Var, 0L, 260L, r53Var);
        this.f = new RectF();
        this.a = i;
        Resources resources = dd1Var.getContext().getResources();
        if (i < 0) {
            i2 = 2131230934;
        } else {
            i2 = 2131230933;
        }
        this.b = resources.getDrawable(i2).mutate();
    }

    public final float a() {
        float L = hm.L(30.0f);
        int i = this.a;
        dd1 dd1Var = this.l;
        if (i < 0) {
            float f = L / 2.0f;
            return Math.max(hm.L(8.0f) + f, (dd1Var.h - hm.L(8.0f)) - f);
        }
        return (L / 2.0f) + dd1Var.n + hm.L(8.0f);
    }

    public final void b(String str) {
        qnb qnbVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        dd1 dd1Var = this.l;
        if (str == null) {
            qnbVar = null;
        } else {
            qnb qnbVar2 = new qnb(str, 14.0f, hm.o());
            qnbVar2.p = b10.d(110.0f, dd1Var.getWidth(), hm.L(40.0f));
            qnbVar = qnbVar2;
        }
        this.h = qnbVar;
        dd1Var.invalidate();
    }
}
