package defpackage;
public final class af5 implements jv3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final z1a a;
    public final b08 b;
    public final boolean[] c = new boolean[4];
    public final ye5 d;
    public final il7 e;
    public ze5 f;
    public long g;
    public String h;
    public o4c i;
    public boolean j;
    public long k;

    public af5(z1a z1aVar) {
        this.a = z1aVar;
        ?? obj = new Object();
        obj.e = new byte[128];
        this.d = obj;
        this.k = -9223372036854775807L;
        this.e = new il7(178);
        this.b = new b08();
    }

    @Override
    public final void b(defpackage.b08 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.af5.b(b08):void");
    }

    @Override
    public final void d() {
        oid.a(this.c);
        ye5 ye5Var = this.d;
        ye5Var.c = false;
        ye5Var.a = 0;
        ye5Var.d = (byte) 0;
        ze5 ze5Var = this.f;
        if (ze5Var != null) {
            ze5Var.b = false;
            ze5Var.c = false;
            ze5Var.d = false;
            ze5Var.e = -1;
        }
        il7 il7Var = this.e;
        if (il7Var != null) {
            il7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        ze5 ze5Var = this.f;
        ze5Var.b = false;
        ze5Var.c = false;
        ze5Var.d = false;
        ze5Var.e = -1;
    }

    @Override
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override
    public final void h(p84 p84Var, b9c b9cVar) {
        b9cVar.a();
        b9cVar.b();
        this.h = b9cVar.e;
        b9cVar.b();
        o4c e0 = p84Var.e0(b9cVar.d, 2);
        this.i = e0;
        this.f = new ze5(e0);
        this.a.b(p84Var, b9cVar);
    }

    @Override
    public final void e() {
    }
}
