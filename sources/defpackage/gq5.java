package defpackage;
public final class gq5 implements d24 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public llc b;
    public final yga c;
    public final String d;
    public final yd8 e;
    public final ox7 f;
    public final boolean[] g = new boolean[4];
    public final fq5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public gq5(yga ygaVar, String str) {
        this.c = ygaVar;
        this.d = str;
        ?? obj = new Object();
        obj.a = new byte[128];
        this.h = obj;
        if (ygaVar != null) {
            this.f = new ox7(178);
            this.e = new yd8();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void a(defpackage.yd8 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq5.a(yd8):void");
    }

    @Override
    public final void c() {
        b3e.a(this.g);
        fq5 fq5Var = this.h;
        fq5Var.d = false;
        fq5Var.b = 0;
        fq5Var.c = 0;
        ox7 ox7Var = this.f;
        if (ox7Var != null) {
            ox7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void e() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override
    public final void f(int i, long j) {
        this.m = j;
    }

    @Override
    public final void g(tf4 tf4Var, iqc iqcVar) {
        iqcVar.a();
        iqcVar.b();
        this.a = iqcVar.e;
        iqcVar.b();
        this.b = tf4Var.m1(iqcVar.d, 2);
        yga ygaVar = this.c;
        if (ygaVar != null) {
            ygaVar.b(tf4Var, iqcVar);
        }
    }

    @Override
    public final void d() {
    }
}
