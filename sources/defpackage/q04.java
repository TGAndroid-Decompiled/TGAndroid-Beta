package defpackage;
public final class q04 {
    public final int a;
    public final long b;
    public final long c;
    public boolean e;
    public final byte g;
    public final ap7 h;
    public boolean d = false;
    public long f = -1;

    public q04(ap7 ap7Var, int i, long j, long j2, byte b) {
        this.g = b;
        this.h = ap7Var;
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final void a() {
        boolean z;
        byte b = this.g;
        ap7 ap7Var = this.h;
        switch (b) {
            case 0:
                x24 x24Var = (x24) ap7Var;
                if (x24Var.u1 != null && x24Var.getVisibility() == 0 && x24Var.L0) {
                    z = true;
                    break;
                } else {
                    z = false;
                    break;
                }
                break;
            default:
                z = ((v27) ap7Var).N();
                break;
        }
        this.d = z;
        if (!z) {
            if (this.e) {
                ce7.s1(this.a).P4(2, 0, this.b, this.c, null);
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
                ce7.s1(this.a).P4(10, 0, this.b, this.c, null);
            }
        }
    }
}
