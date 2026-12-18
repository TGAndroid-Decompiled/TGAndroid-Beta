package defpackage;

import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
public final class ee1 {
    public final int a;
    public final Drawable b;
    public final v61 c;
    public final hn d;
    public final hn e;
    public final RectF f;
    public String g;
    public y2c h;
    public y2c i;
    public float j;
    public boolean k;
    public final fe1 l;

    public ee1(fe1 fe1Var, int i) {
        int i2;
        this.l = fe1Var;
        this.c = new v61(fe1Var);
        i83 i83Var = i83.h;
        this.d = new hn(fe1Var, 0L, 260L, i83Var);
        this.e = new hn(fe1Var, 0L, 260L, i83Var);
        this.f = new RectF();
        this.a = i;
        Resources resources = fe1Var.getContext().getResources();
        if (i < 0) {
            i2 = 2131230936;
        } else {
            i2 = 2131230935;
        }
        this.b = resources.getDrawable(i2).mutate();
    }

    public final float a() {
        float M = cm.M(30.0f);
        int i = this.a;
        fe1 fe1Var = this.l;
        if (i < 0) {
            float f = M / 2.0f;
            return Math.max(cm.M(8.0f) + f, (fe1Var.h - cm.M(8.0f)) - f);
        }
        return (M / 2.0f) + fe1Var.n + cm.M(8.0f);
    }

    public final void b(String str) {
        y2c y2cVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        fe1 fe1Var = this.l;
        if (str == null) {
            y2cVar = null;
        } else {
            y2c y2cVar2 = new y2c(str, 14.0f, cm.o());
            y2cVar2.p = y40.d(110.0f, fe1Var.getWidth(), cm.M(40.0f));
            y2cVar = y2cVar2;
        }
        this.h = y2cVar;
        fe1Var.invalidate();
    }
}
