package defpackage;

import java.util.Arrays;
public abstract class nzb {
    public static final long b = ay.a.objectFieldOffset(nzb.class.getDeclaredField("_size$volatile"));
    private volatile int _size$volatile;
    public k74[] a;

    public final void a(k74 k74Var) {
        k74Var.d((l74) this);
        k74[] k74VarArr = this.a;
        if (k74VarArr == null) {
            k74VarArr = new k74[4];
            this.a = k74VarArr;
        } else if (b() >= k74VarArr.length) {
            k74VarArr = (k74[]) Arrays.copyOf(k74VarArr, b() << 1);
            this.a = k74VarArr;
        }
        int b2 = b();
        ay.a.putIntVolatile(this, b, b2 + 1);
        k74VarArr[b2] = k74Var;
        k74Var.b = b2;
        e(b2);
    }

    public final int b() {
        return ay.a.getIntVolatile(this, b);
    }

    public final void c(k74 k74Var) {
        synchronized (this) {
            if (k74Var.b() != null) {
                d(k74Var.b);
            }
        }
    }

    public final defpackage.k74 d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nzb.d(int):k74");
    }

    public final void e(int i) {
        while (i > 0) {
            k74[] k74VarArr = this.a;
            k74VarArr.getClass();
            int i2 = (i - 1) / 2;
            k74 k74Var = k74VarArr[i2];
            k74Var.getClass();
            k74 k74Var2 = k74VarArr[i];
            k74Var2.getClass();
            if (k74Var.compareTo(k74Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        k74[] k74VarArr = this.a;
        k74VarArr.getClass();
        k74 k74Var = k74VarArr[i2];
        k74Var.getClass();
        k74 k74Var2 = k74VarArr[i];
        k74Var2.getClass();
        k74VarArr[i] = k74Var;
        k74VarArr[i2] = k74Var2;
        k74Var.b = i;
        k74Var2.b = i2;
    }
}
