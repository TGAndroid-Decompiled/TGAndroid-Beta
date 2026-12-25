package defpackage;
public final class mv7 implements d24 {
    public String e;
    public llc f;
    public boolean i;
    public int k;
    public int l;
    public int n;
    public int o;
    public int s;
    public boolean u;
    public byte d = 0;
    public final yd8 a = new yd8(2, new byte[15]);
    public final bh1 b = new bh1();
    public final yd8 c = new yd8();
    public final n21 p = new n21();
    public int q = -2147483647;
    public int r = -1;
    public long t = -1;
    public boolean j = true;
    public boolean m = true;
    public double g = -9.223372036854776E18d;
    public double h = -9.223372036854776E18d;

    @Override
    public final void a(defpackage.yd8 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv7.a(yd8):void");
    }

    @Override
    public final void c() {
        this.d = (byte) 0;
        this.l = 0;
        this.a.K(2);
        this.n = 0;
        this.o = 0;
        this.q = -2147483647;
        this.r = -1;
        this.s = 0;
        this.t = -1L;
        this.u = false;
        this.i = false;
        this.m = true;
        this.j = true;
        this.g = -9.223372036854776E18d;
        this.h = -9.223372036854776E18d;
    }

    @Override
    public final void f(int i, long j) {
        this.k = i;
        if (!this.j && (this.o != 0 || !this.m)) {
            this.i = true;
        }
        if (j != -9223372036854775807L) {
            if (this.i) {
                this.h = j;
            } else {
                this.g = j;
            }
        }
    }

    @Override
    public final void g(tf4 tf4Var, iqc iqcVar) {
        iqcVar.a();
        iqcVar.b();
        this.e = iqcVar.e;
        iqcVar.b();
        this.f = tf4Var.m1(iqcVar.d, 1);
    }

    @Override
    public final void d() {
    }

    @Override
    public final void e() {
    }
}
