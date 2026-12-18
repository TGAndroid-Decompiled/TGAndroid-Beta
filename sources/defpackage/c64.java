package defpackage;
public final class c64 {
    public final int a;
    public final long b;
    public final long c;
    public boolean e;
    public final byte g;
    public final r18 h;
    public boolean d = false;
    public long f = -1;

    public c64(r18 r18Var, int i, long j, long j2, byte b) {
        this.g = b;
        this.h = r18Var;
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final void a() {
        boolean z;
        byte b = this.g;
        r18 r18Var = this.h;
        switch (b) {
            case 0:
                i84 i84Var = (i84) r18Var;
                if (i84Var.x1 != null && i84Var.getVisibility() == 0 && i84Var.O0) {
                    z = true;
                    break;
                } else {
                    z = false;
                    break;
                }
                break;
            default:
                z = ((pd7) r18Var).N();
                break;
        }
        this.d = z;
        if (!z) {
            if (this.e) {
                ep7.s1(this.a).Q4(2, 0, this.b, this.c, null);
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
                ep7.s1(this.a).Q4(10, 0, this.b, this.c, null);
            }
        }
    }
}
