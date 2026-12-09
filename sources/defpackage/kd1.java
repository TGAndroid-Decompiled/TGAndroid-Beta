package defpackage;

import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
public final class kd1 {
    public final int a;
    public final Drawable b;
    public final e61 c;
    public final gn d;
    public final gn e;
    public final RectF f;
    public String g;
    public dtb h;
    public dtb i;
    public float j;
    public boolean k;
    public final ld1 l;

    public kd1(ld1 ld1Var, int i) {
        int i2;
        this.l = ld1Var;
        this.c = new e61(ld1Var);
        t63 t63Var = t63.h;
        this.d = new gn(ld1Var, 0L, 260L, t63Var);
        this.e = new gn(ld1Var, 0L, 260L, t63Var);
        this.f = new RectF();
        this.a = i;
        Resources resources = ld1Var.getContext().getResources();
        if (i < 0) {
            i2 = 2131230936;
        } else {
            i2 = 2131230935;
        }
        this.b = resources.getDrawable(i2).mutate();
    }

    public final float a() {
        float M = bm.M(30.0f);
        int i = this.a;
        ld1 ld1Var = this.l;
        if (i < 0) {
            float f = M / 2.0f;
            return Math.max(bm.M(8.0f) + f, (ld1Var.h - bm.M(8.0f)) - f);
        }
        return (M / 2.0f) + ld1Var.n + bm.M(8.0f);
    }

    public final void b(String str) {
        dtb dtbVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        ld1 ld1Var = this.l;
        if (str == null) {
            dtbVar = null;
        } else {
            dtb dtbVar2 = new dtb(str, 14.0f, bm.o());
            dtbVar2.p = k10.d(110.0f, ld1Var.getWidth(), bm.M(40.0f));
            dtbVar = dtbVar2;
        }
        this.h = dtbVar;
        ld1Var.invalidate();
    }
}
