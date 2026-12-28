package defpackage;
public final class qk5 implements yy3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final w7a a;
    public final z68 b;
    public final boolean[] c = new boolean[4];
    public final ok5 d;
    public final uq7 e;
    public pk5 f;
    public long g;
    public String h;
    public axe i;
    public boolean j;
    public long k;

    public qk5(w7a w7aVar) {
        this.a = w7aVar;
        ?? obj = new Object();
        obj.e = new byte[128];
        this.d = obj;
        this.k = -9223372036854775807L;
        this.e = new uq7(178);
        this.b = new z68();
    }

    @Override
    public final void e(defpackage.z68 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk5.e(z68):void");
    }

    @Override
    public final void g() {
        aeg.a(this.c);
        ok5 ok5Var = this.d;
        ok5Var.c = false;
        ok5Var.a = 0;
        ok5Var.d = (byte) 0;
        pk5 pk5Var = this.f;
        if (pk5Var != null) {
            pk5Var.b = false;
            pk5Var.c = false;
            pk5Var.d = false;
            pk5Var.e = -1;
        }
        uq7 uq7Var = this.e;
        if (uq7Var != null) {
            uq7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override
    public final void i() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        pk5 pk5Var = this.f;
        pk5Var.b = false;
        pk5Var.c = false;
        pk5Var.d = false;
        pk5Var.e = -1;
    }

    @Override
    public final void j(int i, long j) {
        this.k = j;
    }

    @Override
    public final void k(yb4 yb4Var, o1f o1fVar) {
        o1fVar.a();
        o1fVar.b();
        this.h = o1fVar.e;
        o1fVar.b();
        axe X0 = yb4Var.X0(o1fVar.d, 2);
        this.i = X0;
        this.f = new pk5(X0);
        this.a.b(yb4Var, o1fVar);
    }

    @Override
    public final void h() {
    }
}
