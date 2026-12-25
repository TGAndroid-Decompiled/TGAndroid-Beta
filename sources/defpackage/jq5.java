package defpackage;
public final class jq5 implements d24 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final yga a;
    public final yd8 b;
    public final boolean[] c = new boolean[4];
    public final hq5 d;
    public final ox7 e;
    public iq5 f;
    public long g;
    public String h;
    public llc i;
    public boolean j;
    public long k;

    public jq5(yga ygaVar) {
        this.a = ygaVar;
        ?? obj = new Object();
        obj.e = new byte[128];
        this.d = obj;
        this.k = -9223372036854775807L;
        this.e = new ox7(178);
        this.b = new yd8();
    }

    @Override
    public final void a(defpackage.yd8 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq5.a(yd8):void");
    }

    @Override
    public final void c() {
        b3e.a(this.c);
        hq5 hq5Var = this.d;
        hq5Var.c = false;
        hq5Var.a = 0;
        hq5Var.d = (byte) 0;
        iq5 iq5Var = this.f;
        if (iq5Var != null) {
            iq5Var.b = false;
            iq5Var.c = false;
            iq5Var.d = false;
            iq5Var.e = -1;
        }
        ox7 ox7Var = this.e;
        if (ox7Var != null) {
            ox7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override
    public final void e() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        iq5 iq5Var = this.f;
        iq5Var.b = false;
        iq5Var.c = false;
        iq5Var.d = false;
        iq5Var.e = -1;
    }

    @Override
    public final void f(int i, long j) {
        this.k = j;
    }

    @Override
    public final void g(tf4 tf4Var, iqc iqcVar) {
        iqcVar.a();
        iqcVar.b();
        this.h = iqcVar.e;
        iqcVar.b();
        llc m1 = tf4Var.m1(iqcVar.d, 2);
        this.i = m1;
        this.f = new iq5(m1);
        this.a.b(tf4Var, iqcVar);
    }

    @Override
    public final void d() {
    }
}
