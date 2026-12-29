package defpackage;
public final class pk5 implements zy3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public e0f b;
    public final r9a c;
    public final String d;
    public final r88 e;
    public final zr7 f;
    public final boolean[] g = new boolean[4];
    public final ok5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public pk5(r9a r9aVar, String str) {
        this.c = r9aVar;
        this.d = str;
        ?? obj = new Object();
        obj.a = new byte[128];
        this.h = obj;
        if (r9aVar != null) {
            this.f = new zr7(178);
            this.e = new r88();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void e(defpackage.r88 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk5.e(r88):void");
    }

    @Override
    public final void g() {
        thg.a(this.g);
        ok5 ok5Var = this.h;
        ok5Var.d = false;
        ok5Var.b = 0;
        ok5Var.c = 0;
        zr7 zr7Var = this.f;
        if (zr7Var != null) {
            zr7Var.c();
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
    public final void k(zb4 zb4Var, g5f g5fVar) {
        g5fVar.a();
        g5fVar.b();
        this.a = g5fVar.e;
        g5fVar.b();
        this.b = zb4Var.Z0(g5fVar.d, 2);
        r9a r9aVar = this.c;
        if (r9aVar != null) {
            r9aVar.b(zb4Var, g5fVar);
        }
    }

    @Override
    public final void h() {
    }
}
