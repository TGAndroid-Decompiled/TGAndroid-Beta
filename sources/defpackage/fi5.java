package defpackage;
public final class fi5 implements fx3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final h6a a;
    public final l48 b;
    public final boolean[] c = new boolean[4];
    public final di5 d;
    public final lo7 e;
    public ei5 f;
    public long g;
    public String h;
    public j9c i;
    public boolean j;
    public long k;

    public fi5(h6a h6aVar) {
        this.a = h6aVar;
        ?? obj = new Object();
        obj.e = new byte[128];
        this.d = obj;
        this.k = -9223372036854775807L;
        this.e = new lo7(178);
        this.b = new l48();
    }

    @Override
    public final void b(defpackage.l48 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi5.b(l48):void");
    }

    @Override
    public final void d() {
        aod.a(this.c);
        di5 di5Var = this.d;
        di5Var.c = false;
        di5Var.a = 0;
        di5Var.d = (byte) 0;
        ei5 ei5Var = this.f;
        if (ei5Var != null) {
            ei5Var.b = false;
            ei5Var.c = false;
            ei5Var.d = false;
            ei5Var.e = -1;
        }
        lo7 lo7Var = this.e;
        if (lo7Var != null) {
            lo7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        ei5 ei5Var = this.f;
        ei5Var.b = false;
        ei5Var.c = false;
        ei5Var.d = false;
        ei5Var.e = -1;
    }

    @Override
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override
    public final void h(ga4 ga4Var, ydc ydcVar) {
        ydcVar.a();
        ydcVar.b();
        this.h = ydcVar.e;
        ydcVar.b();
        j9c e0 = ga4Var.e0(ydcVar.d, 2);
        this.i = e0;
        this.f = new ei5(e0);
        this.a.b(ga4Var, ydcVar);
    }

    @Override
    public final void e() {
    }
}
