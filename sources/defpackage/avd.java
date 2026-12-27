package defpackage;

import java.util.Arrays;
public abstract class avd {
    public static final long b = cz.a.objectFieldOffset(avd.class.getDeclaredField("_size$volatile"));
    private volatile int _size$volatile;
    public xb4[] a;

    public final void a(xb4 xb4Var) {
        xb4Var.d((yb4) this);
        xb4[] xb4VarArr = this.a;
        if (xb4VarArr == null) {
            xb4VarArr = new xb4[4];
            this.a = xb4VarArr;
        } else if (b() >= xb4VarArr.length) {
            xb4VarArr = (xb4[]) Arrays.copyOf(xb4VarArr, b() << 1);
            this.a = xb4VarArr;
        }
        int b2 = b();
        cz.a.putIntVolatile(this, b, b2 + 1);
        xb4VarArr[b2] = xb4Var;
        xb4Var.b = b2;
        e(b2);
    }

    public final int b() {
        return cz.a.getIntVolatile(this, b);
    }

    public final void c(xb4 xb4Var) {
        synchronized (this) {
            if (xb4Var.b() != null) {
                d(xb4Var.b);
            }
        }
    }

    public final defpackage.xb4 d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.avd.d(int):xb4");
    }

    public final void e(int i) {
        while (i > 0) {
            xb4[] xb4VarArr = this.a;
            xb4VarArr.getClass();
            int i2 = (i - 1) / 2;
            xb4 xb4Var = xb4VarArr[i2];
            xb4Var.getClass();
            xb4 xb4Var2 = xb4VarArr[i];
            xb4Var2.getClass();
            if (xb4Var.compareTo(xb4Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        xb4[] xb4VarArr = this.a;
        xb4VarArr.getClass();
        xb4 xb4Var = xb4VarArr[i2];
        xb4Var.getClass();
        xb4 xb4Var2 = xb4VarArr[i];
        xb4Var2.getClass();
        xb4VarArr[i] = xb4Var;
        xb4VarArr[i2] = xb4Var2;
        xb4Var.b = i;
        xb4Var2.b = i2;
    }
}
