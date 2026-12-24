package defpackage;
public final class aw7 implements e24 {
    public String e;
    public vmc f;
    public boolean i;
    public int k;
    public int l;
    public int n;
    public int o;
    public int s;
    public boolean u;
    public byte d = 0;
    public final ye8 a = new ye8(2, new byte[15]);
    public final dh1 b = new dh1();
    public final ye8 c = new ye8();
    public final p21 p = new p21();
    public int q = -2147483647;
    public int r = -1;
    public long t = -1;
    public boolean j = true;
    public boolean m = true;
    public double g = -9.223372036854776E18d;
    public double h = -9.223372036854776E18d;

    @Override
    public final void a(defpackage.ye8 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aw7.a(ye8):void");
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
    public final void g(vf4 vf4Var, rrc rrcVar) {
        rrcVar.a();
        rrcVar.b();
        this.e = rrcVar.e;
        rrcVar.b();
        this.f = vf4Var.n1(rrcVar.d, 1);
    }

    @Override
    public final void d() {
    }

    @Override
    public final void e() {
    }
}
