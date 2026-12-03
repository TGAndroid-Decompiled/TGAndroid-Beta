package defpackage;
public final class sh5 implements dx3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public u7c b;
    public final y4a c;
    public final String d;
    public final c38 e;
    public final zn7 f;
    public final boolean[] g = new boolean[4];
    public final rh5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public sh5(y4a y4aVar, String str) {
        this.c = y4aVar;
        this.d = str;
        ?? obj = new Object();
        obj.a = new byte[128];
        this.h = obj;
        if (y4aVar != null) {
            this.f = new zn7(178);
            this.e = new c38();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void b(defpackage.c38 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sh5.b(c38):void");
    }

    @Override
    public final void d() {
        kmd.a(this.g);
        rh5 rh5Var = this.h;
        rh5Var.d = false;
        rh5Var.b = 0;
        rh5Var.c = 0;
        zn7 zn7Var = this.f;
        if (zn7Var != null) {
            zn7Var.c();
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
    public final void h(ga4 ga4Var, icc iccVar) {
        iccVar.a();
        iccVar.b();
        this.a = iccVar.e;
        iccVar.b();
        this.b = ga4Var.e0(iccVar.d, 2);
        y4a y4aVar = this.c;
        if (y4aVar != null) {
            y4aVar.b(ga4Var, iccVar);
        }
    }

    @Override
    public final void e() {
    }
}
