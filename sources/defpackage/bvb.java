package defpackage;

import java.util.Arrays;
public abstract class bvb {
    public static final long b = ex.a.objectFieldOffset(bvb.class.getDeclaredField("_size$volatile"));
    private volatile int _size$volatile;
    public n54[] a;

    public final void a(n54 n54Var) {
        n54Var.d((o54) this);
        n54[] n54VarArr = this.a;
        if (n54VarArr == null) {
            n54VarArr = new n54[4];
            this.a = n54VarArr;
        } else if (b() >= n54VarArr.length) {
            n54VarArr = (n54[]) Arrays.copyOf(n54VarArr, b() << 1);
            this.a = n54VarArr;
        }
        int b2 = b();
        ex.a.putIntVolatile(this, b, b2 + 1);
        n54VarArr[b2] = n54Var;
        n54Var.b = b2;
        e(b2);
    }

    public final int b() {
        return ex.a.getIntVolatile(this, b);
    }

    public final void c(n54 n54Var) {
        synchronized (this) {
            if (n54Var.b() != null) {
                d(n54Var.b);
            }
        }
    }

    public final defpackage.n54 d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bvb.d(int):n54");
    }

    public final void e(int i) {
        while (i > 0) {
            n54[] n54VarArr = this.a;
            n54VarArr.getClass();
            int i2 = (i - 1) / 2;
            n54 n54Var = n54VarArr[i2];
            n54Var.getClass();
            n54 n54Var2 = n54VarArr[i];
            n54Var2.getClass();
            if (n54Var.compareTo(n54Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        n54[] n54VarArr = this.a;
        n54VarArr.getClass();
        n54 n54Var = n54VarArr[i2];
        n54Var.getClass();
        n54 n54Var2 = n54VarArr[i];
        n54Var2.getClass();
        n54VarArr[i] = n54Var;
        n54VarArr[i2] = n54Var2;
        n54Var.b = i;
        n54Var2.b = i2;
    }
}
