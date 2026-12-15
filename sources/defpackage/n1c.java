package defpackage;

import java.util.Arrays;
public abstract class n1c {
    public static final long b = cy.a.objectFieldOffset(n1c.class.getDeclaredField("_size$volatile"));
    private volatile int _size$volatile;
    public b84[] a;

    public final void a(b84 b84Var) {
        b84Var.d((c84) this);
        b84[] b84VarArr = this.a;
        if (b84VarArr == null) {
            b84VarArr = new b84[4];
            this.a = b84VarArr;
        } else if (b() >= b84VarArr.length) {
            b84VarArr = (b84[]) Arrays.copyOf(b84VarArr, b() << 1);
            this.a = b84VarArr;
        }
        int b2 = b();
        cy.a.putIntVolatile(this, b, b2 + 1);
        b84VarArr[b2] = b84Var;
        b84Var.b = b2;
        e(b2);
    }

    public final int b() {
        return cy.a.getIntVolatile(this, b);
    }

    public final void c(b84 b84Var) {
        synchronized (this) {
            if (b84Var.b() != null) {
                d(b84Var.b);
            }
        }
    }

    public final defpackage.b84 d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n1c.d(int):b84");
    }

    public final void e(int i) {
        while (i > 0) {
            b84[] b84VarArr = this.a;
            b84VarArr.getClass();
            int i2 = (i - 1) / 2;
            b84 b84Var = b84VarArr[i2];
            b84Var.getClass();
            b84 b84Var2 = b84VarArr[i];
            b84Var2.getClass();
            if (b84Var.compareTo(b84Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        b84[] b84VarArr = this.a;
        b84VarArr.getClass();
        b84 b84Var = b84VarArr[i2];
        b84Var.getClass();
        b84 b84Var2 = b84VarArr[i];
        b84Var2.getClass();
        b84VarArr[i] = b84Var;
        b84VarArr[i2] = b84Var2;
        b84Var.b = i;
        b84Var2.b = i2;
    }
}
