package defpackage;
public final class jk5 implements cy3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public fcc b;
    public final n8a c;
    public final String d;
    public final t68 e;
    public final lq7 f;
    public final boolean[] g = new boolean[4];
    public final ik5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public jk5(n8a n8aVar, String str) {
        this.c = n8aVar;
        this.d = str;
        ?? obj = new Object();
        obj.a = new byte[128];
        this.h = obj;
        if (n8aVar != null) {
            this.f = new lq7(178);
            this.e = new t68();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void b(defpackage.t68 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jk5.b(t68):void");
    }

    @Override
    public final void d() {
        vqd.a(this.g);
        ik5 ik5Var = this.h;
        ik5Var.d = false;
        ik5Var.b = 0;
        ik5Var.c = 0;
        lq7 lq7Var = this.f;
        if (lq7Var != null) {
            lq7Var.c();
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
    public final void h(eb4 eb4Var, vgc vgcVar) {
        vgcVar.a();
        vgcVar.b();
        this.a = vgcVar.e;
        vgcVar.b();
        this.b = eb4Var.m0(vgcVar.d, 2);
        n8a n8aVar = this.c;
        if (n8aVar != null) {
            n8aVar.b(eb4Var, vgcVar);
        }
    }

    @Override
    public final void e() {
    }
}
