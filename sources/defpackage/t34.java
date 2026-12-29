package defpackage;
public final class t34 {
    public final int a;
    public final long b;
    public final long c;
    public boolean e;
    public final byte g;
    public final ax7 h;
    public boolean d = false;
    public long f = -1;

    public t34(ax7 ax7Var, int i, long j, long j2, byte b) {
        this.g = b;
        this.h = ax7Var;
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final void a() {
        boolean z;
        byte b = this.g;
        ax7 ax7Var = this.h;
        switch (b) {
            case 0:
                u54 u54Var = (u54) ax7Var;
                if (u54Var.x1 != null && u54Var.getVisibility() == 0 && u54Var.O0) {
                    z = true;
                    break;
                } else {
                    z = false;
                    break;
                }
                break;
            default:
                z = ((d97) ax7Var).N();
                break;
        }
        this.d = z;
        if (!z) {
            if (this.e) {
                mk7.w1(this.a).U4(2, 0, this.b, this.c, null);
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
                mk7.w1(this.a).U4(10, 0, this.b, this.c, null);
            }
        }
    }
}
