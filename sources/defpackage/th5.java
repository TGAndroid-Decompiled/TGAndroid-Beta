package defpackage;
public final class th5 implements dx3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public v7c b;
    public final z4a c;
    public final String d;
    public final d38 e;
    public final ao7 f;
    public final boolean[] g = new boolean[4];
    public final sh5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public th5(z4a z4aVar, String str) {
        this.c = z4aVar;
        this.d = str;
        ?? obj = new Object();
        obj.a = new byte[128];
        this.h = obj;
        if (z4aVar != null) {
            this.f = new ao7(178);
            this.e = new d38();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void b(defpackage.d38 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.th5.b(d38):void");
    }

    @Override
    public final void d() {
        lmd.a(this.g);
        sh5 sh5Var = this.h;
        sh5Var.d = false;
        sh5Var.b = 0;
        sh5Var.c = 0;
        ao7 ao7Var = this.f;
        if (ao7Var != null) {
            ao7Var.c();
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
    public final void h(ha4 ha4Var, jcc jccVar) {
        jccVar.a();
        jccVar.b();
        this.a = jccVar.e;
        jccVar.b();
        this.b = ha4Var.e0(jccVar.d, 2);
        z4a z4aVar = this.c;
        if (z4aVar != null) {
            z4aVar.b(ha4Var, jccVar);
        }
    }

    @Override
    public final void e() {
    }
}
