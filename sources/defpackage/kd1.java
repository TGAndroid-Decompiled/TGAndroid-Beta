package defpackage;

import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
public final class kd1 {
    public final int a;
    public final Drawable b;
    public final e61 c;
    public final fn d;
    public final fn e;
    public final RectF f;
    public String g;
    public ysb h;
    public ysb i;
    public float j;
    public boolean k;
    public final ld1 l;

    public kd1(ld1 ld1Var, int i) {
        int i2;
        this.l = ld1Var;
        this.c = new e61(ld1Var);
        r63 r63Var = r63.h;
        this.d = new fn(ld1Var, 0L, 260L, r63Var);
        this.e = new fn(ld1Var, 0L, 260L, r63Var);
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
        float M = am.M(30.0f);
        int i = this.a;
        ld1 ld1Var = this.l;
        if (i < 0) {
            float f = M / 2.0f;
            return Math.max(am.M(8.0f) + f, (ld1Var.h - am.M(8.0f)) - f);
        }
        return (M / 2.0f) + ld1Var.n + am.M(8.0f);
    }

    public final void b(String str) {
        ysb ysbVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        ld1 ld1Var = this.l;
        if (str == null) {
            ysbVar = null;
        } else {
            ysb ysbVar2 = new ysb(str, 14.0f, am.o());
            ysbVar2.p = j10.d(110.0f, ld1Var.getWidth(), am.M(40.0f));
            ysbVar = ysbVar2;
        }
        this.h = ysbVar;
        ld1Var.invalidate();
    }
}
