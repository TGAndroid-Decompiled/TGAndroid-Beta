package defpackage;

import android.net.Uri;
public final class su7 {
    public final int a;
    public final long b;
    public final long c;
    public final boolean d;
    public final String e;
    public final s8d f;
    public final iqb g;
    public final jt7 h;
    public final String i;
    public final long j;
    public final String k;
    public final long[] l;
    public final int m;
    public final Uri n;
    public final byte o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final byte s;
    public final vu7 t;

    public su7(vu7 vu7Var, int i, long j, boolean z, long j2, String str, s8d s8dVar, iqb iqbVar, jt7 jt7Var, String str2, long j3, String str3, long[] jArr, int i2, Uri uri, int i3, boolean z2, boolean z3, boolean z4, int i4) {
        this.t = vu7Var;
        this.j = j3;
        this.k = str3;
        this.l = jArr;
        this.m = i2;
        this.n = uri;
        this.o = i3;
        this.p = z2;
        this.q = z3;
        this.r = z4;
        this.s = i4;
        this.a = i;
        this.e = str;
        this.f = s8dVar;
        this.g = iqbVar;
        this.h = jt7Var;
        this.b = j;
        this.d = z;
        this.c = j2;
        this.i = str2;
    }

    public final void a() {
        jt7 jt7Var = this.h;
        boolean z = n21.a;
        int i = this.a;
        if (z) {
            StringBuilder n = loa.n(i, "show dialog notification with id ", " ");
            n.append(this.b);
            n.append(" user=");
            n.append(this.f);
            n.append(" chat=");
            n.append(this.g);
            qe4.l(n.toString());
        }
        try {
            vu7.p0.e(null, i, jt7Var.b());
        } catch (SecurityException e) {
            qe4.g(e, true);
            this.t.S(jt7Var, this.b, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s);
        }
    }
}
