package defpackage;
public final class bh5 implements jw3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final f4a a;
    public final j28 b;
    public final boolean[] c = new boolean[4];
    public final zg5 d;
    public final jn7 e;
    public ah5 f;
    public long g;
    public String h;
    public x6c i;
    public boolean j;
    public long k;

    public bh5(f4a f4aVar) {
        this.a = f4aVar;
        ?? obj = new Object();
        obj.e = new byte[128];
        this.d = obj;
        this.k = -9223372036854775807L;
        this.e = new jn7(178);
        this.b = new j28();
    }

    @Override
    public final void b(defpackage.j28 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh5.b(j28):void");
    }

    @Override
    public final void d() {
        hld.a(this.c);
        zg5 zg5Var = this.d;
        zg5Var.c = false;
        zg5Var.a = 0;
        zg5Var.d = (byte) 0;
        ah5 ah5Var = this.f;
        if (ah5Var != null) {
            ah5Var.b = false;
            ah5Var.c = false;
            ah5Var.d = false;
            ah5Var.e = -1;
        }
        jn7 jn7Var = this.e;
        if (jn7Var != null) {
            jn7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        ah5 ah5Var = this.f;
        ah5Var.b = false;
        ah5Var.c = false;
        ah5Var.d = false;
        ah5Var.e = -1;
    }

    @Override
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override
    public final void h(m94 m94Var, kbc kbcVar) {
        kbcVar.a();
        kbcVar.b();
        this.h = kbcVar.e;
        kbcVar.b();
        x6c c0 = m94Var.c0(kbcVar.d, 2);
        this.i = c0;
        this.f = new ah5(c0);
        this.a.b(m94Var, kbcVar);
    }

    @Override
    public final void e() {
    }
}
