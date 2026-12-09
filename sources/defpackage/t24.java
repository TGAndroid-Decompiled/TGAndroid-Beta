package defpackage;
public final class t24 {
    public final int a;
    public final long b;
    public final long c;
    public boolean e;
    public final byte g;
    public final zu7 h;
    public boolean d = false;
    public long f = -1;

    public t24(zu7 zu7Var, int i, long j, long j2, byte b) {
        this.g = b;
        this.h = zu7Var;
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final void a() {
        boolean z;
        byte b = this.g;
        zu7 zu7Var = this.h;
        switch (b) {
            case 0:
                a54 a54Var = (a54) zu7Var;
                if (a54Var.u1 != null && a54Var.getVisibility() == 0 && a54Var.L0) {
                    z = true;
                    break;
                } else {
                    z = false;
                    break;
                }
                break;
            default:
                z = ((k77) zu7Var).N();
                break;
        }
        this.d = z;
        if (!z) {
            if (this.e) {
                xi7.s1(this.a).Q4(2, 0, this.b, this.c, null);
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
                xi7.s1(this.a).Q4(10, 0, this.b, this.c, null);
            }
        }
    }
}
