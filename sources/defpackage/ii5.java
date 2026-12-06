package defpackage;
public final class ii5 implements jx3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public p9c b;
    public final r6a c;
    public final String d;
    public final r48 e;
    public final ro7 f;
    public final boolean[] g = new boolean[4];
    public final hi5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public ii5(r6a r6aVar, String str) {
        this.c = r6aVar;
        this.d = str;
        ?? obj = new Object();
        obj.a = new byte[128];
        this.h = obj;
        if (r6aVar != null) {
            this.f = new ro7(178);
            this.e = new r48();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void b(defpackage.r48 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ii5.b(r48):void");
    }

    @Override
    public final void d() {
        fod.a(this.g);
        hi5 hi5Var = this.h;
        hi5Var.d = false;
        hi5Var.b = 0;
        hi5Var.c = 0;
        ro7 ro7Var = this.f;
        if (ro7Var != null) {
            ro7Var.c();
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
    public final void h(ka4 ka4Var, eec eecVar) {
        eecVar.a();
        eecVar.b();
        this.a = eecVar.e;
        eecVar.b();
        this.b = ka4Var.a0(eecVar.d, 2);
        r6a r6aVar = this.c;
        if (r6aVar != null) {
            r6aVar.b(ka4Var, eecVar);
        }
    }

    @Override
    public final void e() {
    }
}
