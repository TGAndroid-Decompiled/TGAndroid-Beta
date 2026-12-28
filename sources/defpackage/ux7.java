package defpackage;

import android.net.Uri;
public final class ux7 {
    public final int a;
    public final long b;
    public final boolean c;
    public final String d;
    public final qzc e;
    public final tub f;
    public final lw7 g;
    public final long h;
    public final String i;
    public final long[] j;
    public final int k;
    public final Uri l;
    public final byte m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final byte q;
    public final xx7 r;

    public ux7(xx7 xx7Var, int i, long j, boolean z, String str, qzc qzcVar, tub tubVar, lw7 lw7Var, long j2, String str2, long[] jArr, int i2, Uri uri, int i3, boolean z2, boolean z3, boolean z4, int i4) {
        this.r = xx7Var;
        this.h = j2;
        this.i = str2;
        this.j = jArr;
        this.k = i2;
        this.l = uri;
        this.m = i3;
        this.n = z2;
        this.o = z3;
        this.p = z4;
        this.q = i4;
        this.a = i;
        this.d = str;
        this.e = qzcVar;
        this.f = tubVar;
        this.g = lw7Var;
        this.b = j;
        this.c = z;
    }

    public final void a() {
        lw7 lw7Var = this.g;
        boolean z = y21.a;
        int i = this.a;
        if (z) {
            StringBuilder m = emb.m(i, "show dialog notification with id ", " ");
            m.append(this.b);
            m.append(" user=");
            m.append(this.e);
            m.append(" chat=");
            m.append(this.f);
            tg4.l(m.toString());
        }
        try {
            xx7.p0.e(null, i, lw7Var.b());
        } catch (SecurityException e) {
            tg4.g(e, true);
            this.r.P(lw7Var, this.b, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q);
        }
    }
}
