package defpackage;

import java.util.Arrays;
public abstract class fme {
    public static final long b = ny.a.objectFieldOffset(fme.class.getDeclaredField("_size$volatile"));
    private volatile int _size$volatile;
    public i84[] a;

    public final void a(i84 i84Var) {
        i84Var.d((j84) this);
        i84[] i84VarArr = this.a;
        if (i84VarArr == null) {
            i84VarArr = new i84[4];
            this.a = i84VarArr;
        } else if (b() >= i84VarArr.length) {
            i84VarArr = (i84[]) Arrays.copyOf(i84VarArr, b() << 1);
            this.a = i84VarArr;
        }
        int b2 = b();
        ny.a.putIntVolatile(this, b, b2 + 1);
        i84VarArr[b2] = i84Var;
        i84Var.b = b2;
        e(b2);
    }

    public final int b() {
        return ny.a.getIntVolatile(this, b);
    }

    public final void c(i84 i84Var) {
        synchronized (this) {
            if (i84Var.b() != null) {
                d(i84Var.b);
            }
        }
    }

    public final defpackage.i84 d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fme.d(int):i84");
    }

    public final void e(int i) {
        while (i > 0) {
            i84[] i84VarArr = this.a;
            i84VarArr.getClass();
            int i2 = (i - 1) / 2;
            i84 i84Var = i84VarArr[i2];
            i84Var.getClass();
            i84 i84Var2 = i84VarArr[i];
            i84Var2.getClass();
            if (i84Var.compareTo(i84Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        i84[] i84VarArr = this.a;
        i84VarArr.getClass();
        i84 i84Var = i84VarArr[i2];
        i84Var.getClass();
        i84 i84Var2 = i84VarArr[i];
        i84Var2.getClass();
        i84VarArr[i] = i84Var;
        i84VarArr[i2] = i84Var2;
        i84Var.b = i;
        i84Var2.b = i2;
    }
}
