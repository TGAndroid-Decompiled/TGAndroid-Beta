package defpackage;
public final class nh5 implements hx3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public m8f b;
    public final q3a c;
    public final String d;
    public final h48 e;
    public final un7 f;
    public final boolean[] g = new boolean[4];
    public final mh5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public nh5(q3a q3aVar, String str) {
        this.c = q3aVar;
        this.d = str;
        ?? obj = new Object();
        obj.a = new byte[128];
        this.h = obj;
        if (q3aVar != null) {
            this.f = new un7(178);
            this.e = new h48();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void c(defpackage.h48 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nh5.c(h48):void");
    }

    @Override
    public final void d() {
        jpg.a(this.g);
        mh5 mh5Var = this.h;
        mh5Var.d = false;
        mh5Var.b = 0;
        mh5Var.c = 0;
        un7 un7Var = this.f;
        if (un7Var != null) {
            un7Var.c();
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
    public final void h(y94 y94Var, mdf mdfVar) {
        mdfVar.a();
        mdfVar.b();
        this.a = mdfVar.e;
        mdfVar.b();
        this.b = y94Var.D1(mdfVar.d, 2);
        q3a q3aVar = this.c;
        if (q3aVar != null) {
            q3aVar.b(y94Var, mdfVar);
        }
    }

    @Override
    public final void e() {
    }
}
