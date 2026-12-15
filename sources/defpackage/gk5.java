package defpackage;
public final class gk5 implements zx3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public wbc b;
    public final j8a c;
    public final String d;
    public final p68 e;
    public final hq7 f;
    public final boolean[] g = new boolean[4];
    public final fk5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public gk5(j8a j8aVar, String str) {
        this.c = j8aVar;
        this.d = str;
        ?? obj = new Object();
        obj.a = new byte[128];
        this.h = obj;
        if (j8aVar != null) {
            this.f = new hq7(178);
            this.e = new p68();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void b(defpackage.p68 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk5.b(p68):void");
    }

    @Override
    public final void d() {
        jqd.a(this.g);
        fk5 fk5Var = this.h;
        fk5Var.d = false;
        fk5Var.b = 0;
        fk5Var.c = 0;
        hq7 hq7Var = this.f;
        if (hq7Var != null) {
            hq7Var.c();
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
    public final void h(bb4 bb4Var, mgc mgcVar) {
        mgcVar.a();
        mgcVar.b();
        this.a = mgcVar.e;
        mgcVar.b();
        this.b = bb4Var.m0(mgcVar.d, 2);
        j8a j8aVar = this.c;
        if (j8aVar != null) {
            j8aVar.b(bb4Var, mgcVar);
        }
    }

    @Override
    public final void e() {
    }
}
