package defpackage;

import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
public final class ef1 {
    public final int a;
    public final Drawable b;
    public final v71 c;
    public final io d;
    public final io e;
    public final RectF f;
    public String g;
    public z4c h;
    public z4c i;
    public float j;
    public boolean k;
    public final ff1 l;

    public ef1(ff1 ff1Var, int i) {
        int i2;
        this.l = ff1Var;
        this.c = new v71(ff1Var);
        m93 m93Var = m93.h;
        this.d = new io(ff1Var, 0L, 260L, m93Var);
        this.e = new io(ff1Var, 0L, 260L, m93Var);
        this.f = new RectF();
        this.a = i;
        Resources resources = ff1Var.getContext().getResources();
        if (i < 0) {
            i2 = 2131230937;
        } else {
            i2 = 2131230936;
        }
        this.b = resources.getDrawable(i2).mutate();
    }

    public final float a() {
        float M = cn.M(30.0f);
        int i = this.a;
        ff1 ff1Var = this.l;
        if (i < 0) {
            float f = M / 2.0f;
            return Math.max(cn.M(8.0f) + f, (ff1Var.h - cn.M(8.0f)) - f);
        }
        return (M / 2.0f) + ff1Var.n + cn.M(8.0f);
    }

    public final void b(String str) {
        z4c z4cVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        ff1 ff1Var = this.l;
        if (str == null) {
            z4cVar = null;
        } else {
            z4c z4cVar2 = new z4c(str, 14.0f, cn.o());
            z4cVar2.p = y50.d(110.0f, ff1Var.getWidth(), cn.M(40.0f));
            z4cVar = z4cVar2;
        }
        this.h = z4cVar;
        ff1Var.invalidate();
    }
}
