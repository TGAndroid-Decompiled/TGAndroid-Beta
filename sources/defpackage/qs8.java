package defpackage;
public final class qs8 implements jnc {
    public int a = 0;
    public byte b;
    public final ss8 c;

    public qs8(ss8 ss8Var) {
        this.c = ss8Var;
    }

    @Override
    public final void a(int i) {
        int i2 = this.a;
        ss8 ss8Var = this.c;
        ?? r2 = ss8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                ss8Var.n = (byte) 1;
            } else {
                ss8Var.n = (byte) 2;
            }
            ss8Var.b();
        } else if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        ss8 ss8Var = this.c;
        ss8Var.y = i;
        ss8Var.x = f;
        ss8Var.d();
    }

    @Override
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            ss8 ss8Var = this.c;
            ss8Var.n = b;
            ss8Var.b();
        }
    }
}
