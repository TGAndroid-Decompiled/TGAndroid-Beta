package defpackage;
public final class m14 {
    public final int a;
    public final long b;
    public final long c;
    public boolean e;
    public final byte g;
    public final kp7 h;
    public boolean d = false;
    public long f = -1;

    public m14(kp7 kp7Var, int i, long j, long j2, byte b) {
        this.g = b;
        this.h = kp7Var;
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final void a() {
        boolean z;
        byte b = this.g;
        kp7 kp7Var = this.h;
        switch (b) {
            case 0:
                t34 t34Var = (t34) kp7Var;
                if (t34Var.u1 != null && t34Var.getVisibility() == 0 && t34Var.L0) {
                    z = true;
                    break;
                } else {
                    z = false;
                    break;
                }
                break;
            default:
                z = ((p37) kp7Var).N();
                break;
        }
        this.d = z;
        if (!z) {
            if (this.e) {
                ye7.t1(this.a).Q4(2, 0, this.b, this.c, null);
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
                ye7.t1(this.a).Q4(10, 0, this.b, this.c, null);
            }
        }
    }
}
