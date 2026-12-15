package defpackage;
public final class lk5 implements cy3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public hcc b;
    public final p8a c;
    public final String d;
    public final v68 e;
    public final nq7 f;
    public final boolean[] g = new boolean[4];
    public final kk5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public lk5(p8a p8aVar, String str) {
        this.c = p8aVar;
        this.d = str;
        ?? obj = new Object();
        obj.a = new byte[128];
        this.h = obj;
        if (p8aVar != null) {
            this.f = new nq7(178);
            this.e = new v68();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void b(defpackage.v68 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lk5.b(v68):void");
    }

    @Override
    public final void d() {
        xqd.a(this.g);
        kk5 kk5Var = this.h;
        kk5Var.d = false;
        kk5Var.b = 0;
        kk5Var.c = 0;
        nq7 nq7Var = this.f;
        if (nq7Var != null) {
            nq7Var.c();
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
    public final void h(eb4 eb4Var, xgc xgcVar) {
        xgcVar.a();
        xgcVar.b();
        this.a = xgcVar.e;
        xgcVar.b();
        this.b = eb4Var.m0(xgcVar.d, 2);
        p8a p8aVar = this.c;
        if (p8aVar != null) {
            p8aVar.b(eb4Var, xgcVar);
        }
    }

    @Override
    public final void e() {
    }
}
