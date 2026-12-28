package defpackage;
public final class nk5 implements yy3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public axe b;
    public final w7a c;
    public final String d;
    public final z68 e;
    public final uq7 f;
    public final boolean[] g = new boolean[4];
    public final mk5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public nk5(w7a w7aVar, String str) {
        this.c = w7aVar;
        this.d = str;
        ?? obj = new Object();
        obj.a = new byte[128];
        this.h = obj;
        if (w7aVar != null) {
            this.f = new uq7(178);
            this.e = new z68();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void e(defpackage.z68 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nk5.e(z68):void");
    }

    @Override
    public final void g() {
        aeg.a(this.g);
        mk5 mk5Var = this.h;
        mk5Var.d = false;
        mk5Var.b = 0;
        mk5Var.c = 0;
        uq7 uq7Var = this.f;
        if (uq7Var != null) {
            uq7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void i() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override
    public final void j(int i, long j) {
        this.m = j;
    }

    @Override
    public final void k(yb4 yb4Var, o1f o1fVar) {
        o1fVar.a();
        o1fVar.b();
        this.a = o1fVar.e;
        o1fVar.b();
        this.b = yb4Var.X0(o1fVar.d, 2);
        w7a w7aVar = this.c;
        if (w7aVar != null) {
            w7aVar.b(yb4Var, o1fVar);
        }
    }

    @Override
    public final void h() {
    }
}
