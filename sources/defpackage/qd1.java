package defpackage;

import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
public final class qd1 {
    public final int a;
    public final Drawable b;
    public final m61 c;
    public final sn d;
    public final sn e;
    public final RectF f;
    public String g;
    public mie h;
    public mie i;
    public float j;
    public boolean k;
    public final rd1 l;

    public qd1(rd1 rd1Var, int i) {
        int i2;
        this.l = rd1Var;
        this.c = new m61(rd1Var);
        i63 i63Var = i63.h;
        this.d = new sn(rd1Var, 0L, 260L, i63Var);
        this.e = new sn(rd1Var, 0L, 260L, i63Var);
        this.f = new RectF();
        this.a = i;
        Resources resources = rd1Var.getContext().getResources();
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
        rd1 rd1Var = this.l;
        if (i < 0) {
            float f = M / 2.0f;
            return Math.max(nm.M(8.0f) + f, (rd1Var.h - nm.M(8.0f)) - f);
        }
        return (M / 2.0f) + rd1Var.n + nm.M(8.0f);
    }

    public final void b(String str) {
        mie mieVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        rd1 rd1Var = this.l;
        if (str == null) {
            mieVar = null;
        } else {
            mie mieVar2 = new mie(str, 14.0f, nm.o());
            mieVar2.p = h50.d(110.0f, rd1Var.getWidth(), nm.M(40.0f));
            mieVar = mieVar2;
        }
        this.h = mieVar;
        rd1Var.invalidate();
    }
}
