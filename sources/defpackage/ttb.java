package defpackage;

import java.util.Arrays;
public abstract class ttb {
    public static final long b = ex.a.objectFieldOffset(ttb.class.getDeclaredField("_size$volatile"));
    private volatile int _size$volatile;
    public l54[] a;

    public final void a(l54 l54Var) {
        l54Var.d((m54) this);
        l54[] l54VarArr = this.a;
        if (l54VarArr == null) {
            l54VarArr = new l54[4];
            this.a = l54VarArr;
        } else if (b() >= l54VarArr.length) {
            l54VarArr = (l54[]) Arrays.copyOf(l54VarArr, b() << 1);
            this.a = l54VarArr;
        }
        int b2 = b();
        ex.a.putIntVolatile(this, b, b2 + 1);
        l54VarArr[b2] = l54Var;
        l54Var.b = b2;
        e(b2);
    }

    public final int b() {
        return ex.a.getIntVolatile(this, b);
    }

    public final void c(l54 l54Var) {
        synchronized (this) {
            if (l54Var.b() != null) {
                d(l54Var.b);
            }
        }
    }

    public final defpackage.l54 d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ttb.d(int):l54");
    }

    public final void e(int i) {
        while (i > 0) {
            l54[] l54VarArr = this.a;
            l54VarArr.getClass();
            int i2 = (i - 1) / 2;
            l54 l54Var = l54VarArr[i2];
            l54Var.getClass();
            l54 l54Var2 = l54VarArr[i];
            l54Var2.getClass();
            if (l54Var.compareTo(l54Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        l54[] l54VarArr = this.a;
        l54VarArr.getClass();
        l54 l54Var = l54VarArr[i2];
        l54Var.getClass();
        l54 l54Var2 = l54VarArr[i];
        l54Var2.getClass();
        l54VarArr[i] = l54Var;
        l54VarArr[i2] = l54Var2;
        l54Var.b = i;
        l54Var2.b = i2;
    }
}
