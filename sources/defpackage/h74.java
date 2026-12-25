package defpackage;
public final class h74 {
    public final int a;
    public final long b;
    public final long c;
    public boolean e;
    public final byte g;
    public final r28 h;
    public boolean d = false;
    public long f = -1;

    public h74(r28 r28Var, int i, long j, long j2, byte b) {
        this.g = b;
        this.h = r28Var;
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final void a() {
        boolean z;
        byte b = this.g;
        r28 r28Var = this.h;
        switch (b) {
            case 0:
                n94 n94Var = (n94) r28Var;
                if (n94Var.x1 != null && n94Var.getVisibility() == 0 && n94Var.O0) {
                    z = true;
                    break;
                } else {
                    z = false;
                    break;
                }
                break;
            default:
                z = ((ne7) r28Var).N();
                break;
        }
        this.d = z;
        if (!z) {
            if (this.e) {
                cq7.w1(this.a).V4(2, 0, this.b, this.c, null);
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
                cq7.w1(this.a).V4(10, 0, this.b, this.c, null);
            }
        }
    }
}
