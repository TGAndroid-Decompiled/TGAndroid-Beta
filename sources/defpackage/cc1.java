package defpackage;

import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
public final class cc1 {
    public final int a;
    public final Drawable b;
    public final w41 c;
    public final lm d;
    public final lm e;
    public final RectF f;
    public String g;
    public enb h;
    public enb i;
    public float j;
    public boolean k;
    public final dc1 l;

    public cc1(dc1 dc1Var, int i) {
        int i2;
        this.l = dc1Var;
        this.c = new w41(dc1Var);
        t43 t43Var = t43.h;
        this.d = new lm(dc1Var, 0L, 260L, t43Var);
        this.e = new lm(dc1Var, 0L, 260L, t43Var);
        this.f = new RectF();
        this.a = i;
        Resources resources = dc1Var.getContext().getResources();
        if (i < 0) {
            i2 = 2131230936;
        } else {
            i2 = 2131230935;
        }
        this.b = resources.getDrawable(i2).mutate();
    }

    public final float a() {
        float M = gl.M(30.0f);
        int i = this.a;
        dc1 dc1Var = this.l;
        if (i < 0) {
            float f = M / 2.0f;
            return Math.max(gl.M(8.0f) + f, (dc1Var.h - gl.M(8.0f)) - f);
        }
        return (M / 2.0f) + dc1Var.n + gl.M(8.0f);
    }

    public final void b(String str) {
        enb enbVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        dc1 dc1Var = this.l;
        if (str == null) {
            enbVar = null;
        } else {
            enb enbVar2 = new enb(str, 14.0f, gl.o());
            enbVar2.p = b00.d(110.0f, dc1Var.getWidth(), gl.M(40.0f));
            enbVar = enbVar2;
        }
        this.h = enbVar;
        dc1Var.invalidate();
    }
}
