package defpackage;

import java.util.Arrays;
public abstract class axb {
    public static final long b = rx.a.objectFieldOffset(axb.class.getDeclaredField("_size$volatile"));
    private volatile int _size$volatile;
    public e74[] a;

    public final void a(e74 e74Var) {
        e74Var.d((f74) this);
        e74[] e74VarArr = this.a;
        if (e74VarArr == null) {
            e74VarArr = new e74[4];
            this.a = e74VarArr;
        } else if (b() >= e74VarArr.length) {
            e74VarArr = (e74[]) Arrays.copyOf(e74VarArr, b() << 1);
            this.a = e74VarArr;
        }
        int b2 = b();
        rx.a.putIntVolatile(this, b, b2 + 1);
        e74VarArr[b2] = e74Var;
        e74Var.b = b2;
        e(b2);
    }

    public final int b() {
        return rx.a.getIntVolatile(this, b);
    }

    public final void c(e74 e74Var) {
        synchronized (this) {
            if (e74Var.b() != null) {
                d(e74Var.b);
            }
        }
    }

    public final defpackage.e74 d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.axb.d(int):e74");
    }

    public final void e(int i) {
        while (i > 0) {
            e74[] e74VarArr = this.a;
            e74VarArr.getClass();
            int i2 = (i - 1) / 2;
            e74 e74Var = e74VarArr[i2];
            e74Var.getClass();
            e74 e74Var2 = e74VarArr[i];
            e74Var2.getClass();
            if (e74Var.compareTo(e74Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        e74[] e74VarArr = this.a;
        e74VarArr.getClass();
        e74 e74Var = e74VarArr[i2];
        e74Var.getClass();
        e74 e74Var2 = e74VarArr[i];
        e74Var2.getClass();
        e74VarArr[i] = e74Var;
        e74VarArr[i2] = e74Var2;
        e74Var.b = i;
        e74Var2.b = i2;
    }
}
