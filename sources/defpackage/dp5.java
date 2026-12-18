package defpackage;
public final class dp5 implements x04 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public rkc b;
    public final jga c;
    public final String d;
    public final jd8 e;
    public final rw7 f;
    public final boolean[] g = new boolean[4];
    public final cp5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public dp5(jga jgaVar, String str) {
        this.c = jgaVar;
        this.d = str;
        ?? obj = new Object();
        obj.a = new byte[128];
        this.h = obj;
        if (jgaVar != null) {
            this.f = new rw7(178);
            this.e = new jd8();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void b(defpackage.jd8 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dp5.b(jd8):void");
    }

    @Override
    public final void d() {
        h1e.a(this.g);
        cp5 cp5Var = this.h;
        cp5Var.d = false;
        cp5Var.b = 0;
        cp5Var.c = 0;
        rw7 rw7Var = this.f;
        if (rw7Var != null) {
            rw7Var.c();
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
    public final void h(re4 re4Var, mpc mpcVar) {
        mpcVar.a();
        mpcVar.b();
        this.a = mpcVar.e;
        mpcVar.b();
        this.b = re4Var.I1(mpcVar.d, 2);
        jga jgaVar = this.c;
        if (jgaVar != null) {
            jgaVar.b(re4Var, mpcVar);
        }
    }

    @Override
    public final void e() {
    }
}
