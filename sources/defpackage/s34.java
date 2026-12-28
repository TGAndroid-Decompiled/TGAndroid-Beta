package defpackage;
public final class s34 {
    public final int a;
    public final long b;
    public final long c;
    public boolean e;
    public final byte g;
    public final uv7 h;
    public boolean d = false;
    public long f = -1;

    public s34(uv7 uv7Var, int i, long j, long j2, byte b) {
        this.g = b;
        this.h = uv7Var;
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final void a() {
        boolean z;
        byte b = this.g;
        uv7 uv7Var = this.h;
        switch (b) {
            case 0:
                t54 t54Var = (t54) uv7Var;
                if (t54Var.x1 != null && t54Var.getVisibility() == 0 && t54Var.O0) {
                    z = true;
                    break;
                } else {
                    z = false;
                    break;
                }
                break;
            default:
                z = ((x77) uv7Var).N();
                break;
        }
        this.d = z;
        if (!z) {
            if (this.e) {
                gj7.w1(this.a).W4(2, 0, this.b, this.c, null);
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
                gj7.w1(this.a).W4(10, 0, this.b, this.c, null);
            }
        }
    }
}
