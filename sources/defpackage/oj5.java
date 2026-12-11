package defpackage;
public final class oj5 implements lx3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final f7a a;
    public final o58 b;
    public final boolean[] c = new boolean[4];
    public final mj5 d;
    public final lp7 e;
    public nj5 f;
    public long g;
    public String h;
    public dac i;
    public boolean j;
    public long k;

    public oj5(f7a f7aVar) {
        this.a = f7aVar;
        ?? obj = new Object();
        obj.e = new byte[128];
        this.d = obj;
        this.k = -9223372036854775807L;
        this.e = new lp7(178);
        this.b = new o58();
    }

    @Override
    public final void b(defpackage.o58 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oj5.b(o58):void");
    }

    @Override
    public final void d() {
        rod.a(this.c);
        mj5 mj5Var = this.d;
        mj5Var.c = false;
        mj5Var.a = 0;
        mj5Var.d = (byte) 0;
        nj5 nj5Var = this.f;
        if (nj5Var != null) {
            nj5Var.b = false;
            nj5Var.c = false;
            nj5Var.d = false;
            nj5Var.e = -1;
        }
        lp7 lp7Var = this.e;
        if (lp7Var != null) {
            lp7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        nj5 nj5Var = this.f;
        nj5Var.b = false;
        nj5Var.c = false;
        nj5Var.d = false;
        nj5Var.e = -1;
    }

    @Override
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override
    public final void h(na4 na4Var, tec tecVar) {
        tecVar.a();
        tecVar.b();
        this.h = tecVar.e;
        tecVar.b();
        dac o0 = na4Var.o0(tecVar.d, 2);
        this.i = o0;
        this.f = new nj5(o0);
        this.a.b(na4Var, tecVar);
    }

    @Override
    public final void e() {
    }
}
