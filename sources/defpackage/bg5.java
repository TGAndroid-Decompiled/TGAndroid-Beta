package defpackage;
public final class bg5 implements mv3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public v5c b;
    public final g3a c;
    public final String d;
    public final i18 e;
    public final km7 f;
    public final boolean[] g = new boolean[4];
    public final ag5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public bg5(g3a g3aVar, String str) {
        this.c = g3aVar;
        this.d = str;
        ?? obj = new Object();
        obj.a = new byte[128];
        this.h = obj;
        if (g3aVar != null) {
            this.f = new km7(178);
            this.e = new i18();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void b(defpackage.i18 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bg5.b(i18):void");
    }

    @Override
    public final void d() {
        hkd.a(this.g);
        ag5 ag5Var = this.h;
        ag5Var.d = false;
        ag5Var.b = 0;
        ag5Var.c = 0;
        km7 km7Var = this.f;
        if (km7Var != null) {
            km7Var.c();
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
    public final void h(r84 r84Var, iac iacVar) {
        iacVar.a();
        iacVar.b();
        this.a = iacVar.e;
        iacVar.b();
        this.b = r84Var.e0(iacVar.d, 2);
        g3a g3aVar = this.c;
        if (g3aVar != null) {
            g3aVar.b(r84Var, iacVar);
        }
    }

    @Override
    public final void e() {
    }
}
