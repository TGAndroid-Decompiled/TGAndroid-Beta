package defpackage;
public final class li5 implements jx3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final r6a a;
    public final r48 b;
    public final boolean[] c = new boolean[4];
    public final ji5 d;
    public final ro7 e;
    public ki5 f;
    public long g;
    public String h;
    public p9c i;
    public boolean j;
    public long k;

    public li5(r6a r6aVar) {
        this.a = r6aVar;
        ?? obj = new Object();
        obj.e = new byte[128];
        this.d = obj;
        this.k = -9223372036854775807L;
        this.e = new ro7(178);
        this.b = new r48();
    }

    @Override
    public final void b(defpackage.r48 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.li5.b(r48):void");
    }

    @Override
    public final void d() {
        fod.a(this.c);
        ji5 ji5Var = this.d;
        ji5Var.c = false;
        ji5Var.a = 0;
        ji5Var.d = (byte) 0;
        ki5 ki5Var = this.f;
        if (ki5Var != null) {
            ki5Var.b = false;
            ki5Var.c = false;
            ki5Var.d = false;
            ki5Var.e = -1;
        }
        ro7 ro7Var = this.e;
        if (ro7Var != null) {
            ro7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        ki5 ki5Var = this.f;
        ki5Var.b = false;
        ki5Var.c = false;
        ki5Var.d = false;
        ki5Var.e = -1;
    }

    @Override
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override
    public final void h(ka4 ka4Var, eec eecVar) {
        eecVar.a();
        eecVar.b();
        this.h = eecVar.e;
        eecVar.b();
        p9c a0 = ka4Var.a0(eecVar.d, 2);
        this.i = a0;
        this.f = new ki5(a0);
        this.a.b(ka4Var, eecVar);
    }

    @Override
    public final void e() {
    }
}
