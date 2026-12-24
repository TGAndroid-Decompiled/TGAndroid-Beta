package defpackage;
public final class kq5 implements e24 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public vmc b;
    public final yha c;
    public final String d;
    public final ye8 e;
    public final cy7 f;
    public final boolean[] g = new boolean[4];
    public final jq5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public kq5(yha yhaVar, String str) {
        this.c = yhaVar;
        this.d = str;
        ?? obj = new Object();
        obj.a = new byte[128];
        this.h = obj;
        if (yhaVar != null) {
            this.f = new cy7(178);
            this.e = new ye8();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void a(defpackage.ye8 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kq5.a(ye8):void");
    }

    @Override
    public final void c() {
        v3e.a(this.g);
        jq5 jq5Var = this.h;
        jq5Var.d = false;
        jq5Var.b = 0;
        jq5Var.c = 0;
        cy7 cy7Var = this.f;
        if (cy7Var != null) {
            cy7Var.c();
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
    public final void g(vf4 vf4Var, rrc rrcVar) {
        rrcVar.a();
        rrcVar.b();
        this.a = rrcVar.e;
        rrcVar.b();
        this.b = vf4Var.n1(rrcVar.d, 2);
        yha yhaVar = this.c;
        if (yhaVar != null) {
            yhaVar.b(vf4Var, rrcVar);
        }
    }

    @Override
    public final void d() {
    }
}
