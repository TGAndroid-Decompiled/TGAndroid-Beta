package defpackage;
public final class mj5 implements nx3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public jac b;
    public final l7a c;
    public final String d;
    public final z58 e;
    public final yp7 f;
    public final boolean[] g = new boolean[4];
    public final lj5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public mj5(l7a l7aVar, String str) {
        this.c = l7aVar;
        this.d = str;
        ?? obj = new Object();
        obj.a = new byte[128];
        this.h = obj;
        if (l7aVar != null) {
            this.f = new yp7(178);
            this.e = new z58();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void b(defpackage.z58 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj5.b(z58):void");
    }

    @Override
    public final void d() {
        yod.a(this.g);
        lj5 lj5Var = this.h;
        lj5Var.d = false;
        lj5Var.b = 0;
        lj5Var.c = 0;
        yp7 yp7Var = this.f;
        if (yp7Var != null) {
            yp7Var.c();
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
    public final void h(oa4 oa4Var, yec yecVar) {
        yecVar.a();
        yecVar.b();
        this.a = yecVar.e;
        yecVar.b();
        this.b = oa4Var.m0(yecVar.d, 2);
        l7a l7aVar = this.c;
        if (l7aVar != null) {
            l7aVar.b(oa4Var, yecVar);
        }
    }

    @Override
    public final void e() {
    }
}
