package defpackage;

import java.util.Arrays;
public abstract class e1c {
    public static final long b = cy.a.objectFieldOffset(e1c.class.getDeclaredField("_size$volatile"));
    private volatile int _size$volatile;
    public y74[] a;

    public final void a(y74 y74Var) {
        y74Var.d((z74) this);
        y74[] y74VarArr = this.a;
        if (y74VarArr == null) {
            y74VarArr = new y74[4];
            this.a = y74VarArr;
        } else if (b() >= y74VarArr.length) {
            y74VarArr = (y74[]) Arrays.copyOf(y74VarArr, b() << 1);
            this.a = y74VarArr;
        }
        int b2 = b();
        cy.a.putIntVolatile(this, b, b2 + 1);
        y74VarArr[b2] = y74Var;
        y74Var.b = b2;
        e(b2);
    }

    public final int b() {
        return cy.a.getIntVolatile(this, b);
    }

    public final void c(y74 y74Var) {
        synchronized (this) {
            if (y74Var.b() != null) {
                d(y74Var.b);
            }
        }
    }

    public final defpackage.y74 d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e1c.d(int):y74");
    }

    public final void e(int i) {
        while (i > 0) {
            y74[] y74VarArr = this.a;
            y74VarArr.getClass();
            int i2 = (i - 1) / 2;
            y74 y74Var = y74VarArr[i2];
            y74Var.getClass();
            y74 y74Var2 = y74VarArr[i];
            y74Var2.getClass();
            if (y74Var.compareTo(y74Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        y74[] y74VarArr = this.a;
        y74VarArr.getClass();
        y74 y74Var = y74VarArr[i2];
        y74Var.getClass();
        y74 y74Var2 = y74VarArr[i];
        y74Var2.getClass();
        y74VarArr[i] = y74Var;
        y74VarArr[i2] = y74Var2;
        y74Var.b = i;
        y74Var2.b = i2;
    }
}
