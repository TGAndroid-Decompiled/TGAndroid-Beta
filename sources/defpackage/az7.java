package defpackage;

import android.net.Uri;
public final class az7 {
    public final int a;
    public final long b;
    public final boolean c;
    public final String d;
    public final k2d e;
    public final bxb f;
    public final rx7 g;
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
    public final dz7 r;

    public az7(dz7 dz7Var, int i, long j, boolean z, String str, k2d k2dVar, bxb bxbVar, rx7 rx7Var, long j2, String str2, long[] jArr, int i2, Uri uri, int i3, boolean z2, boolean z3, boolean z4, int i4) {
        this.r = dz7Var;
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
        this.e = k2dVar;
        this.f = bxbVar;
        this.g = rx7Var;
        this.b = j;
        this.c = z;
    }

    public final void a() {
        rx7 rx7Var = this.g;
        boolean z = z21.a;
        int i = this.a;
        if (z) {
            StringBuilder m = mob.m(i, "show dialog notification with id ", " ");
            m.append(this.b);
            m.append(" user=");
            m.append(this.e);
            m.append(" chat=");
            m.append(this.f);
            ug4.l(m.toString());
        }
        try {
            dz7.p0.e(null, i, rx7Var.b());
        } catch (SecurityException e) {
            ug4.g(e, true);
            this.r.P(rx7Var, this.b, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q);
        }
    }
}
