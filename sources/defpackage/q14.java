package defpackage;
public final class q14 {
    public final int a;
    public final long b;
    public final long c;
    public boolean e;
    public final byte g;
    public final jr7 h;
    public boolean d = false;
    public long f = -1;

    public q14(jr7 jr7Var, int i, long j, long j2, byte b) {
        this.g = b;
        this.h = jr7Var;
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final void a() {
        boolean z;
        byte b = this.g;
        jr7 jr7Var = this.h;
        switch (b) {
            case 0:
                x34 x34Var = (x34) jr7Var;
                if (x34Var.u1 != null && x34Var.getVisibility() == 0 && x34Var.L0) {
                    z = true;
                    break;
                } else {
                    z = false;
                    break;
                }
                break;
            default:
                z = ((w47) jr7Var).N();
                break;
        }
        this.d = z;
        if (!z) {
            if (this.e) {
                fg7.s1(this.a).P4(2, 0, this.b, this.c, null);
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
                fg7.s1(this.a).P4(10, 0, this.b, this.c, null);
            }
        }
    }
}
