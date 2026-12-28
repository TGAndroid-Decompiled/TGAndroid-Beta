package defpackage;
public final class so7 implements yy3 {
    public String e;
    public axe f;
    public boolean i;
    public int k;
    public int l;
    public int n;
    public int o;
    public int s;
    public boolean u;
    public byte d = 0;
    public final z68 a = new z68(2, new byte[15]);
    public final of1 b = new of1();
    public final z68 c = new z68();
    public final h11 p = new h11();
    public int q = -2147483647;
    public int r = -1;
    public long t = -1;
    public boolean j = true;
    public boolean m = true;
    public double g = -9.223372036854776E18d;
    public double h = -9.223372036854776E18d;

    @Override
    public final void e(defpackage.z68 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.so7.e(z68):void");
    }

    @Override
    public final void g() {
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
    public final void j(int i, long j) {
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
    public final void k(yb4 yb4Var, o1f o1fVar) {
        o1fVar.a();
        o1fVar.b();
        this.e = o1fVar.e;
        o1fVar.b();
        this.f = yb4Var.X0(o1fVar.d, 1);
    }

    @Override
    public final void h() {
    }

    @Override
    public final void i() {
    }
}
