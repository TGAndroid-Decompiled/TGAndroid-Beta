package defpackage;
public final class ci5 implements fx3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public j9c b;
    public final h6a c;
    public final String d;
    public final l48 e;
    public final lo7 f;
    public final boolean[] g = new boolean[4];
    public final bi5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public ci5(h6a h6aVar, String str) {
        this.c = h6aVar;
        this.d = str;
        ?? obj = new Object();
        obj.a = new byte[128];
        this.h = obj;
        if (h6aVar != null) {
            this.f = new lo7(178);
            this.e = new l48();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void b(defpackage.l48 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci5.b(l48):void");
    }

    @Override
    public final void d() {
        aod.a(this.g);
        bi5 bi5Var = this.h;
        bi5Var.d = false;
        bi5Var.b = 0;
        bi5Var.c = 0;
        lo7 lo7Var = this.f;
        if (lo7Var != null) {
            lo7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void f() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override
    public final void h(ga4 ga4Var, ydc ydcVar) {
        ydcVar.a();
        ydcVar.b();
        this.a = ydcVar.e;
        ydcVar.b();
        this.b = ga4Var.e0(ydcVar.d, 2);
        h6a h6aVar = this.c;
        if (h6aVar != null) {
            h6aVar.b(ga4Var, ydcVar);
        }
    }

    @Override
    public final void e() {
    }
}
