package defpackage;
public final class bq5 implements z14 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public z5e b;
    public final rha c;
    public final String d;
    public final te8 e;
    public final yx7 f;
    public final boolean[] g = new boolean[4];
    public final aq5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public bq5(rha rhaVar, String str) {
        this.c = rhaVar;
        this.d = str;
        ?? obj = new Object();
        obj.a = new byte[128];
        this.h = obj;
        if (rhaVar != null) {
            this.f = new yx7(178);
            this.e = new te8();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void a(defpackage.te8 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bq5.a(te8):void");
    }

    @Override
    public final void c() {
        rnf.a(this.g);
        aq5 aq5Var = this.h;
        aq5Var.d = false;
        aq5Var.b = 0;
        aq5Var.c = 0;
        yx7 yx7Var = this.f;
        if (yx7Var != null) {
            yx7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void e() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override
    public final void f(int i, long j) {
        this.m = j;
    }

    @Override
    public final void g(of4 of4Var, vae vaeVar) {
        vaeVar.a();
        vaeVar.b();
        this.a = vaeVar.e;
        vaeVar.b();
        this.b = of4Var.E0(vaeVar.d, 2);
        rha rhaVar = this.c;
        if (rhaVar != null) {
            rhaVar.b(of4Var, vaeVar);
        }
    }

    @Override
    public final void d() {
    }
}
