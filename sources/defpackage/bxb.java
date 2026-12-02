package defpackage;

import java.util.Arrays;
public abstract class bxb {
    public static final long b = qx.a.objectFieldOffset(bxb.class.getDeclaredField("_size$volatile"));
    private volatile int _size$volatile;
    public d74[] a;

    public final void a(d74 d74Var) {
        d74Var.d((e74) this);
        d74[] d74VarArr = this.a;
        if (d74VarArr == null) {
            d74VarArr = new d74[4];
            this.a = d74VarArr;
        } else if (b() >= d74VarArr.length) {
            d74VarArr = (d74[]) Arrays.copyOf(d74VarArr, b() << 1);
            this.a = d74VarArr;
        }
        int b2 = b();
        qx.a.putIntVolatile(this, b, b2 + 1);
        d74VarArr[b2] = d74Var;
        d74Var.b = b2;
        e(b2);
    }

    public final int b() {
        return qx.a.getIntVolatile(this, b);
    }

    public final void c(d74 d74Var) {
        synchronized (this) {
            if (d74Var.b() != null) {
                d(d74Var.b);
            }
        }
    }

    public final defpackage.d74 d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bxb.d(int):d74");
    }

    public final void e(int i) {
        while (i > 0) {
            d74[] d74VarArr = this.a;
            d74VarArr.getClass();
            int i2 = (i - 1) / 2;
            d74 d74Var = d74VarArr[i2];
            d74Var.getClass();
            d74 d74Var2 = d74VarArr[i];
            d74Var2.getClass();
            if (d74Var.compareTo(d74Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        d74[] d74VarArr = this.a;
        d74VarArr.getClass();
        d74 d74Var = d74VarArr[i2];
        d74Var.getClass();
        d74 d74Var2 = d74VarArr[i];
        d74Var2.getClass();
        d74VarArr[i] = d74Var;
        d74VarArr[i2] = d74Var2;
        d74Var.b = i;
        d74Var2.b = i2;
    }
}
