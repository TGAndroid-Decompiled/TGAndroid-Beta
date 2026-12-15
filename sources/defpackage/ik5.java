package defpackage;
public final class ik5 implements by3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public dcc b;
    public final m8a c;
    public final String d;
    public final s68 e;
    public final kq7 f;
    public final boolean[] g = new boolean[4];
    public final hk5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public ik5(m8a m8aVar, String str) {
        this.c = m8aVar;
        this.d = str;
        ?? obj = new Object();
        obj.a = new byte[128];
        this.h = obj;
        if (m8aVar != null) {
            this.f = new kq7(178);
            this.e = new s68();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void b(defpackage.s68 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ik5.b(s68):void");
    }

    @Override
    public final void d() {
        tqd.a(this.g);
        hk5 hk5Var = this.h;
        hk5Var.d = false;
        hk5Var.b = 0;
        hk5Var.c = 0;
        kq7 kq7Var = this.f;
        if (kq7Var != null) {
            kq7Var.c();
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
    public final void h(db4 db4Var, tgc tgcVar) {
        tgcVar.a();
        tgcVar.b();
        this.a = tgcVar.e;
        tgcVar.b();
        this.b = db4Var.m0(tgcVar.d, 2);
        m8a m8aVar = this.c;
        if (m8aVar != null) {
            m8aVar.b(db4Var, tgcVar);
        }
    }

    @Override
    public final void e() {
    }
}
