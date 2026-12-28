package defpackage;

import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
public final class pd1 {
    public final int a;
    public final Drawable b;
    public final l61 c;
    public final sn d;
    public final sn e;
    public final RectF f;
    public String g;
    public qfe h;
    public qfe i;
    public float j;
    public boolean k;
    public final qd1 l;

    public pd1(qd1 qd1Var, int i) {
        int i2;
        this.l = qd1Var;
        this.c = new l61(qd1Var);
        h63 h63Var = h63.h;
        this.d = new sn(qd1Var, 0L, 260L, h63Var);
        this.e = new sn(qd1Var, 0L, 260L, h63Var);
        this.f = new RectF();
        this.a = i;
        Resources resources = qd1Var.getContext().getResources();
        if (i < 0) {
            i2 = 2131230937;
        } else {
            i2 = 2131230936;
        }
        this.b = resources.getDrawable(i2).mutate();
    }

    public final float a() {
        float M = nm.M(30.0f);
        int i = this.a;
        qd1 qd1Var = this.l;
        if (i < 0) {
            float f = M / 2.0f;
            return Math.max(nm.M(8.0f) + f, (qd1Var.h - nm.M(8.0f)) - f);
        }
        return (M / 2.0f) + qd1Var.n + nm.M(8.0f);
    }

    public final void b(String str) {
        qfe qfeVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        qd1 qd1Var = this.l;
        if (str == null) {
            qfeVar = null;
        } else {
            qfe qfeVar2 = new qfe(str, 14.0f, nm.o());
            qfeVar2.p = h50.d(110.0f, qd1Var.getWidth(), nm.M(40.0f));
            qfeVar = qfeVar2;
        }
        this.h = qfeVar;
        qd1Var.invalidate();
    }
}
