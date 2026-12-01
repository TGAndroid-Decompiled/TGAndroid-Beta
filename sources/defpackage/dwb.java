package defpackage;

import java.util.Arrays;
public abstract class dwb {
    public static final long b = dx.a.objectFieldOffset(dwb.class.getDeclaredField("_size$volatile"));
    private volatile int _size$volatile;
    public i64[] a;

    public final void a(i64 i64Var) {
        i64Var.d((j64) this);
        i64[] i64VarArr = this.a;
        if (i64VarArr == null) {
            i64VarArr = new i64[4];
            this.a = i64VarArr;
        } else if (b() >= i64VarArr.length) {
            i64VarArr = (i64[]) Arrays.copyOf(i64VarArr, b() << 1);
            this.a = i64VarArr;
        }
        int b2 = b();
        dx.a.putIntVolatile(this, b, b2 + 1);
        i64VarArr[b2] = i64Var;
        i64Var.b = b2;
        e(b2);
    }

    public final int b() {
        return dx.a.getIntVolatile(this, b);
    }

    public final void c(i64 i64Var) {
        synchronized (this) {
            if (i64Var.b() != null) {
                d(i64Var.b);
            }
        }
    }

    public final defpackage.i64 d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dwb.d(int):i64");
    }

    public final void e(int i) {
        while (i > 0) {
            i64[] i64VarArr = this.a;
            i64VarArr.getClass();
            int i2 = (i - 1) / 2;
            i64 i64Var = i64VarArr[i2];
            i64Var.getClass();
            i64 i64Var2 = i64VarArr[i];
            i64Var2.getClass();
            if (i64Var.compareTo(i64Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        i64[] i64VarArr = this.a;
        i64VarArr.getClass();
        i64 i64Var = i64VarArr[i2];
        i64Var.getClass();
        i64 i64Var2 = i64VarArr[i];
        i64Var2.getClass();
        i64VarArr[i] = i64Var;
        i64VarArr[i2] = i64Var2;
        i64Var.b = i;
        i64Var2.b = i2;
    }
}
