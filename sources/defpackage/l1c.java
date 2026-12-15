package defpackage;

import java.util.Arrays;
public abstract class l1c {
    public static final long b = cy.a.objectFieldOffset(l1c.class.getDeclaredField("_size$volatile"));
    private volatile int _size$volatile;
    public a84[] a;

    public final void a(a84 a84Var) {
        a84Var.d((b84) this);
        a84[] a84VarArr = this.a;
        if (a84VarArr == null) {
            a84VarArr = new a84[4];
            this.a = a84VarArr;
        } else if (b() >= a84VarArr.length) {
            a84VarArr = (a84[]) Arrays.copyOf(a84VarArr, b() << 1);
            this.a = a84VarArr;
        }
        int b2 = b();
        cy.a.putIntVolatile(this, b, b2 + 1);
        a84VarArr[b2] = a84Var;
        a84Var.b = b2;
        e(b2);
    }

    public final int b() {
        return cy.a.getIntVolatile(this, b);
    }

    public final void c(a84 a84Var) {
        synchronized (this) {
            if (a84Var.b() != null) {
                d(a84Var.b);
            }
        }
    }

    public final defpackage.a84 d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l1c.d(int):a84");
    }

    public final void e(int i) {
        while (i > 0) {
            a84[] a84VarArr = this.a;
            a84VarArr.getClass();
            int i2 = (i - 1) / 2;
            a84 a84Var = a84VarArr[i2];
            a84Var.getClass();
            a84 a84Var2 = a84VarArr[i];
            a84Var2.getClass();
            if (a84Var.compareTo(a84Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        a84[] a84VarArr = this.a;
        a84VarArr.getClass();
        a84 a84Var = a84VarArr[i2];
        a84Var.getClass();
        a84 a84Var2 = a84VarArr[i];
        a84Var2.getClass();
        a84VarArr[i] = a84Var;
        a84VarArr[i2] = a84Var2;
        a84Var.b = i;
        a84Var2.b = i2;
    }
}
