package defpackage;

import java.util.Arrays;
public abstract class gub {
    public static final long b = fy.a.objectFieldOffset(gub.class.getDeclaredField("_size$volatile"));
    private volatile int _size$volatile;
    public g64[] a;

    public final void a(g64 g64Var) {
        g64Var.d((h64) this);
        g64[] g64VarArr = this.a;
        if (g64VarArr == null) {
            g64VarArr = new g64[4];
            this.a = g64VarArr;
        } else if (b() >= g64VarArr.length) {
            g64VarArr = (g64[]) Arrays.copyOf(g64VarArr, b() << 1);
            this.a = g64VarArr;
        }
        int b2 = b();
        fy.a.putIntVolatile(this, b, b2 + 1);
        g64VarArr[b2] = g64Var;
        g64Var.b = b2;
        e(b2);
    }

    public final int b() {
        return fy.a.getIntVolatile(this, b);
    }

    public final void c(g64 g64Var) {
        synchronized (this) {
            if (g64Var.b() != null) {
                d(g64Var.b);
            }
        }
    }

    public final defpackage.g64 d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gub.d(int):g64");
    }

    public final void e(int i) {
        while (i > 0) {
            g64[] g64VarArr = this.a;
            g64VarArr.getClass();
            int i2 = (i - 1) / 2;
            g64 g64Var = g64VarArr[i2];
            g64Var.getClass();
            g64 g64Var2 = g64VarArr[i];
            g64Var2.getClass();
            if (g64Var.compareTo(g64Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        g64[] g64VarArr = this.a;
        g64VarArr.getClass();
        g64 g64Var = g64VarArr[i2];
        g64Var.getClass();
        g64 g64Var2 = g64VarArr[i];
        g64Var2.getClass();
        g64VarArr[i] = g64Var;
        g64VarArr[i2] = g64Var2;
        g64Var.b = i;
        g64Var2.b = i2;
    }
}
