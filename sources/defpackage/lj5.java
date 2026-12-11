package defpackage;
public final class lj5 implements lx3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public dac b;
    public final f7a c;
    public final String d;
    public final o58 e;
    public final lp7 f;
    public final boolean[] g = new boolean[4];
    public final kj5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public lj5(f7a f7aVar, String str) {
        this.c = f7aVar;
        this.d = str;
        ?? obj = new Object();
        obj.a = new byte[128];
        this.h = obj;
        if (f7aVar != null) {
            this.f = new lp7(178);
            this.e = new o58();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void b(defpackage.o58 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lj5.b(o58):void");
    }

    @Override
    public final void d() {
        rod.a(this.g);
        kj5 kj5Var = this.h;
        kj5Var.d = false;
        kj5Var.b = 0;
        kj5Var.c = 0;
        lp7 lp7Var = this.f;
        if (lp7Var != null) {
            lp7Var.c();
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
    public final void h(na4 na4Var, tec tecVar) {
        tecVar.a();
        tecVar.b();
        this.a = tecVar.e;
        tecVar.b();
        this.b = na4Var.o0(tecVar.d, 2);
        f7a f7aVar = this.c;
        if (f7aVar != null) {
            f7aVar.b(na4Var, tecVar);
        }
    }

    @Override
    public final void e() {
    }
}
