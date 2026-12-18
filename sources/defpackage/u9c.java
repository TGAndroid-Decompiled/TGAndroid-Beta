package defpackage;

import java.util.Arrays;
public abstract class u9c {
    public static final long b = ey.a.objectFieldOffset(u9c.class.getDeclaredField("_size$volatile"));
    private volatile int _size$volatile;
    public xa4[] a;

    public final void a(xa4 xa4Var) {
        xa4Var.d((ya4) this);
        xa4[] xa4VarArr = this.a;
        if (xa4VarArr == null) {
            xa4VarArr = new xa4[4];
            this.a = xa4VarArr;
        } else if (b() >= xa4VarArr.length) {
            xa4VarArr = (xa4[]) Arrays.copyOf(xa4VarArr, b() << 1);
            this.a = xa4VarArr;
        }
        int b2 = b();
        ey.a.putIntVolatile(this, b, b2 + 1);
        xa4VarArr[b2] = xa4Var;
        xa4Var.b = b2;
        e(b2);
    }

    public final int b() {
        return ey.a.getIntVolatile(this, b);
    }

    public final void c(xa4 xa4Var) {
        synchronized (this) {
            if (xa4Var.b() != null) {
                d(xa4Var.b);
            }
        }
    }

    public final defpackage.xa4 d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u9c.d(int):xa4");
    }

    public final void e(int i) {
        while (i > 0) {
            xa4[] xa4VarArr = this.a;
            xa4VarArr.getClass();
            int i2 = (i - 1) / 2;
            xa4 xa4Var = xa4VarArr[i2];
            xa4Var.getClass();
            xa4 xa4Var2 = xa4VarArr[i];
            xa4Var2.getClass();
            if (xa4Var.compareTo(xa4Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        xa4[] xa4VarArr = this.a;
        xa4VarArr.getClass();
        xa4 xa4Var = xa4VarArr[i2];
        xa4Var.getClass();
        xa4 xa4Var2 = xa4VarArr[i];
        xa4Var2.getClass();
        xa4VarArr[i] = xa4Var;
        xa4VarArr[i2] = xa4Var2;
        xa4Var.b = i;
        xa4Var2.b = i2;
    }
}
