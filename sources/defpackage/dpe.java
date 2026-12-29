package defpackage;

import java.util.Arrays;
public abstract class dpe {
    public static final long b = ny.a.objectFieldOffset(dpe.class.getDeclaredField("_size$volatile"));
    private volatile int _size$volatile;
    public j84[] a;

    public final void a(j84 j84Var) {
        j84Var.d((k84) this);
        j84[] j84VarArr = this.a;
        if (j84VarArr == null) {
            j84VarArr = new j84[4];
            this.a = j84VarArr;
        } else if (b() >= j84VarArr.length) {
            j84VarArr = (j84[]) Arrays.copyOf(j84VarArr, b() << 1);
            this.a = j84VarArr;
        }
        int b2 = b();
        ny.a.putIntVolatile(this, b, b2 + 1);
        j84VarArr[b2] = j84Var;
        j84Var.b = b2;
        e(b2);
    }

    public final int b() {
        return ny.a.getIntVolatile(this, b);
    }

    public final void c(j84 j84Var) {
        synchronized (this) {
            if (j84Var.b() != null) {
                d(j84Var.b);
            }
        }
    }

    public final defpackage.j84 d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dpe.d(int):j84");
    }

    public final void e(int i) {
        while (i > 0) {
            j84[] j84VarArr = this.a;
            j84VarArr.getClass();
            int i2 = (i - 1) / 2;
            j84 j84Var = j84VarArr[i2];
            j84Var.getClass();
            j84 j84Var2 = j84VarArr[i];
            j84Var2.getClass();
            if (j84Var.compareTo(j84Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        j84[] j84VarArr = this.a;
        j84VarArr.getClass();
        j84 j84Var = j84VarArr[i2];
        j84Var.getClass();
        j84 j84Var2 = j84VarArr[i];
        j84Var2.getClass();
        j84VarArr[i] = j84Var;
        j84VarArr[i2] = j84Var2;
        j84Var.b = i;
        j84Var2.b = i2;
    }
}
