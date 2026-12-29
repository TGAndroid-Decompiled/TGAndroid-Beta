package defpackage;
public final class sk5 implements zy3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final r9a a;
    public final r88 b;
    public final boolean[] c = new boolean[4];
    public final qk5 d;
    public final zr7 e;
    public rk5 f;
    public long g;
    public String h;
    public e0f i;
    public boolean j;
    public long k;

    public sk5(r9a r9aVar) {
        this.a = r9aVar;
        ?? obj = new Object();
        obj.e = new byte[128];
        this.d = obj;
        this.k = -9223372036854775807L;
        this.e = new zr7(178);
        this.b = new r88();
    }

    @Override
    public final void e(defpackage.r88 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sk5.e(r88):void");
    }

    @Override
    public final void g() {
        thg.a(this.c);
        qk5 qk5Var = this.d;
        qk5Var.c = false;
        qk5Var.a = 0;
        qk5Var.d = (byte) 0;
        rk5 rk5Var = this.f;
        if (rk5Var != null) {
            rk5Var.b = false;
            rk5Var.c = false;
            rk5Var.d = false;
            rk5Var.e = -1;
        }
        zr7 zr7Var = this.e;
        if (zr7Var != null) {
            zr7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override
    public final void i() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        rk5 rk5Var = this.f;
        rk5Var.b = false;
        rk5Var.c = false;
        rk5Var.d = false;
        rk5Var.e = -1;
    }

    @Override
    public final void j(int i, long j) {
        this.k = j;
    }

    @Override
    public final void k(zb4 zb4Var, g5f g5fVar) {
        g5fVar.a();
        g5fVar.b();
        this.h = g5fVar.e;
        g5fVar.b();
        e0f Z0 = zb4Var.Z0(g5fVar.d, 2);
        this.i = Z0;
        this.f = new rk5(Z0);
        this.a.b(zb4Var, g5fVar);
    }

    @Override
    public final void h() {
    }
}
