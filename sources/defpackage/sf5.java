package defpackage;
public final class sf5 implements fw3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public y4c b;
    public final h2a c;
    public final String d;
    public final n08 e;
    public final dm7 f;
    public final boolean[] g = new boolean[4];
    public final rf5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public sf5(h2a h2aVar, String str) {
        this.c = h2aVar;
        this.d = str;
        ?? obj = new Object();
        obj.a = new byte[128];
        this.h = obj;
        if (h2aVar != null) {
            this.f = new dm7(178);
            this.e = new n08();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void b(defpackage.n08 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sf5.b(n08):void");
    }

    @Override
    public final void d() {
        bjd.a(this.g);
        rf5 rf5Var = this.h;
        rf5Var.d = false;
        rf5Var.b = 0;
        rf5Var.c = 0;
        dm7 dm7Var = this.f;
        if (dm7Var != null) {
            dm7Var.c();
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
    public final void h(j94 j94Var, m9c m9cVar) {
        m9cVar.a();
        m9cVar.b();
        this.a = m9cVar.e;
        m9cVar.b();
        this.b = j94Var.e0(m9cVar.d, 2);
        h2a h2aVar = this.c;
        if (h2aVar != null) {
            h2aVar.b(j94Var, m9cVar);
        }
    }

    @Override
    public final void e() {
    }
}
