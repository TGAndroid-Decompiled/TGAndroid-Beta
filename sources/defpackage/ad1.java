package defpackage;

import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
public final class ad1 {
    public final int a;
    public final Drawable b;
    public final u51 c;
    public final um d;
    public final um e;
    public final RectF f;
    public String g;
    public nqb h;
    public nqb i;
    public float j;
    public boolean k;
    public final bd1 l;

    public ad1(bd1 bd1Var, int i) {
        int i2;
        this.l = bd1Var;
        this.c = new u51(bd1Var);
        k63 k63Var = k63.h;
        this.d = new um(bd1Var, 0L, 260L, k63Var);
        this.e = new um(bd1Var, 0L, 260L, k63Var);
        this.f = new RectF();
        this.a = i;
        Resources resources = bd1Var.getContext().getResources();
        if (i < 0) {
            i2 = 2131230936;
        } else {
            i2 = 2131230935;
        }
        this.b = resources.getDrawable(i2).mutate();
    }

    public final float a() {
        float M = pl.M(30.0f);
        int i = this.a;
        bd1 bd1Var = this.l;
        if (i < 0) {
            float f = M / 2.0f;
            return Math.max(pl.M(8.0f) + f, (bd1Var.h - pl.M(8.0f)) - f);
        }
        return (M / 2.0f) + bd1Var.n + pl.M(8.0f);
    }

    public final void b(String str) {
        nqb nqbVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        bd1 bd1Var = this.l;
        if (str == null) {
            nqbVar = null;
        } else {
            nqb nqbVar2 = new nqb(str, 14.0f, pl.o());
            nqbVar2.p = a10.d(110.0f, bd1Var.getWidth(), pl.M(40.0f));
            nqbVar = nqbVar2;
        }
        this.h = nqbVar;
        bd1Var.invalidate();
    }
}
