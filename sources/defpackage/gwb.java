package defpackage;

import java.util.Arrays;
public abstract class gwb {
    public static final long b = dx.a.objectFieldOffset(gwb.class.getDeclaredField("_size$volatile"));
    private volatile int _size$volatile;
    public j64[] a;

    public final void a(j64 j64Var) {
        j64Var.d((k64) this);
        j64[] j64VarArr = this.a;
        if (j64VarArr == null) {
            j64VarArr = new j64[4];
            this.a = j64VarArr;
        } else if (b() >= j64VarArr.length) {
            j64VarArr = (j64[]) Arrays.copyOf(j64VarArr, b() << 1);
            this.a = j64VarArr;
        }
        int b2 = b();
        dx.a.putIntVolatile(this, b, b2 + 1);
        j64VarArr[b2] = j64Var;
        j64Var.b = b2;
        e(b2);
    }

    public final int b() {
        return dx.a.getIntVolatile(this, b);
    }

    public final void c(j64 j64Var) {
        synchronized (this) {
            if (j64Var.b() != null) {
                d(j64Var.b);
            }
        }
    }

    public final defpackage.j64 d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gwb.d(int):j64");
    }

    public final void e(int i) {
        while (i > 0) {
            j64[] j64VarArr = this.a;
            j64VarArr.getClass();
            int i2 = (i - 1) / 2;
            j64 j64Var = j64VarArr[i2];
            j64Var.getClass();
            j64 j64Var2 = j64VarArr[i];
            j64Var2.getClass();
            if (j64Var.compareTo(j64Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        j64[] j64VarArr = this.a;
        j64VarArr.getClass();
        j64 j64Var = j64VarArr[i2];
        j64Var.getClass();
        j64 j64Var2 = j64VarArr[i];
        j64Var2.getClass();
        j64VarArr[i] = j64Var;
        j64VarArr[i2] = j64Var2;
        j64Var.b = i;
        j64Var2.b = i2;
    }
}
