package defpackage;
public final class h34 {
    public final int a;
    public final long b;
    public final long c;
    public boolean e;
    public final byte g;
    public final nv7 h;
    public boolean d = false;
    public long f = -1;

    public h34(nv7 nv7Var, int i, long j, long j2, byte b) {
        this.g = b;
        this.h = nv7Var;
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final void a() {
        boolean z;
        byte b = this.g;
        nv7 nv7Var = this.h;
        switch (b) {
            case 0:
                o54 o54Var = (o54) nv7Var;
                if (o54Var.u1 != null && o54Var.getVisibility() == 0 && o54Var.L0) {
                    z = true;
                    break;
                } else {
                    z = false;
                    break;
                }
                break;
            default:
                z = ((w77) nv7Var).N();
                break;
        }
        this.d = z;
        if (!z) {
            if (this.e) {
                lj7.s1(this.a).Q4(2, 0, this.b, this.c, null);
            }
            this.f = -1L;
        }
    }

    public final void b() {
        if (this.d) {
            if (this.f == -1) {
                this.f = System.currentTimeMillis();
            } else if (System.currentTimeMillis() - this.f > 2000) {
                this.e = true;
                this.f = System.currentTimeMillis();
                lj7.s1(this.a).Q4(10, 0, this.b, this.c, null);
            }
        }
    }
}
