package defpackage;
public final class ci0 implements t96 {
    public final t96 a;
    public byte b = 0;
    public int c = -1;
    public int d = -1;

    public ci0(t96 t96Var) {
        this.a = t96Var;
    }

    @Override
    public final void I(int i, int i2) {
        int i3;
        if (this.b == 1 && i >= (i3 = this.c)) {
            int i4 = this.d;
            if (i <= i3 + i4) {
                this.d = i4 + i2;
                this.c = Math.min(i, i3);
                return;
            }
        }
        a();
        this.c = i;
        this.d = i2;
        this.b = (byte) 1;
    }

    @Override
    public final void R0(int i, int i2) {
        int i3;
        int i4;
        int i5;
        if (this.b == 3 && i <= (i4 = this.d + (i3 = this.c)) && (i5 = i + i2) >= i3) {
            this.c = Math.min(i, i3);
            this.d = Math.max(i4, i5) - this.c;
            return;
        }
        a();
        this.c = i;
        this.d = i2;
        this.b = (byte) 3;
    }

    public final void a() {
        byte b = this.b;
        if (b == 0) {
            return;
        }
        t96 t96Var = this.a;
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    t96Var.R0(this.c, this.d);
                }
            } else {
                t96Var.x0(this.c, this.d);
            }
        } else {
            t96Var.I(this.c, this.d);
        }
        this.b = (byte) 0;
    }

    @Override
    public final void f(int i, int i2) {
        a();
        this.a.f(i, i2);
    }

    @Override
    public final void x0(int i, int i2) {
        int i3;
        if (this.b == 2 && (i3 = this.c) >= i && i3 <= i + i2) {
            this.d += i2;
            this.c = i;
            return;
        }
        a();
        this.c = i;
        this.d = i2;
        this.b = (byte) 2;
    }
}
