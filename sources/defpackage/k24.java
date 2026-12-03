package defpackage;
public final class k24 {
    public final int a;
    public final long b;
    public final long c;
    public boolean e;
    public final byte g;
    public final zr7 h;
    public boolean d = false;
    public long f = -1;

    public k24(zr7 zr7Var, int i, long j, long j2, byte b) {
        this.g = b;
        this.h = zr7Var;
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final void a() {
        boolean z;
        byte b = this.g;
        zr7 zr7Var = this.h;
        switch (b) {
            case 0:
                r44 r44Var = (r44) zr7Var;
                if (r44Var.u1 != null && r44Var.getVisibility() == 0 && r44Var.L0) {
                    z = true;
                    break;
                } else {
                    z = false;
                    break;
                }
                break;
            default:
                z = ((o57) zr7Var).N();
                break;
        }
        this.d = z;
        if (!z) {
            if (this.e) {
                yg7.s1(this.a).O4(2, 0, this.b, this.c, null);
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
                yg7.s1(this.a).O4(10, 0, this.b, this.c, null);
            }
        }
    }
}
