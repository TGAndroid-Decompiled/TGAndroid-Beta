package defpackage;
public final class l24 {
    public final int a;
    public final long b;
    public final long c;
    public boolean e;
    public final byte g;
    public final as7 h;
    public boolean d = false;
    public long f = -1;

    public l24(as7 as7Var, int i, long j, long j2, byte b) {
        this.g = b;
        this.h = as7Var;
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final void a() {
        boolean z;
        byte b = this.g;
        as7 as7Var = this.h;
        switch (b) {
            case 0:
                s44 s44Var = (s44) as7Var;
                if (s44Var.u1 != null && s44Var.getVisibility() == 0 && s44Var.L0) {
                    z = true;
                    break;
                } else {
                    z = false;
                    break;
                }
                break;
            default:
                z = ((q57) as7Var).N();
                break;
        }
        this.d = z;
        if (!z) {
            if (this.e) {
                ah7.s1(this.a).Q4(2, 0, this.b, this.c, null);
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
                ah7.s1(this.a).Q4(10, 0, this.b, this.c, null);
            }
        }
    }
}
