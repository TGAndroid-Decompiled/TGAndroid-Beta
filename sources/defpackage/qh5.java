package defpackage;
public final class qh5 implements hx3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final q3a a;
    public final h48 b;
    public final boolean[] c = new boolean[4];
    public final oh5 d;
    public final un7 e;
    public ph5 f;
    public long g;
    public String h;
    public m8f i;
    public boolean j;
    public long k;

    public qh5(q3a q3aVar) {
        this.a = q3aVar;
        ?? obj = new Object();
        obj.e = new byte[128];
        this.d = obj;
        this.k = -9223372036854775807L;
        this.e = new un7(178);
        this.b = new h48();
    }

    @Override
    public final void c(defpackage.h48 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qh5.c(h48):void");
    }

    @Override
    public final void d() {
        jpg.a(this.c);
        oh5 oh5Var = this.d;
        oh5Var.c = false;
        oh5Var.a = 0;
        oh5Var.d = (byte) 0;
        ph5 ph5Var = this.f;
        if (ph5Var != null) {
            ph5Var.b = false;
            ph5Var.c = false;
            ph5Var.d = false;
            ph5Var.e = -1;
        }
        un7 un7Var = this.e;
        if (un7Var != null) {
            un7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        ph5 ph5Var = this.f;
        ph5Var.b = false;
        ph5Var.c = false;
        ph5Var.d = false;
        ph5Var.e = -1;
    }

    @Override
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override
    public final void h(y94 y94Var, mdf mdfVar) {
        mdfVar.a();
        mdfVar.b();
        this.h = mdfVar.e;
        mdfVar.b();
        m8f D1 = y94Var.D1(mdfVar.d, 2);
        this.i = D1;
        this.f = new ph5(D1);
        this.a.b(y94Var, mdfVar);
    }

    @Override
    public final void e() {
    }
}
