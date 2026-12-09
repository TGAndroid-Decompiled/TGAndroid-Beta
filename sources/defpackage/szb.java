package defpackage;

import java.util.Arrays;
public abstract class szb {
    public static final long b = cy.a.objectFieldOffset(szb.class.getDeclaredField("_size$volatile"));
    private volatile int _size$volatile;
    public l74[] a;

    public final void a(l74 l74Var) {
        l74Var.d((m74) this);
        l74[] l74VarArr = this.a;
        if (l74VarArr == null) {
            l74VarArr = new l74[4];
            this.a = l74VarArr;
        } else if (b() >= l74VarArr.length) {
            l74VarArr = (l74[]) Arrays.copyOf(l74VarArr, b() << 1);
            this.a = l74VarArr;
        }
        int b2 = b();
        cy.a.putIntVolatile(this, b, b2 + 1);
        l74VarArr[b2] = l74Var;
        l74Var.b = b2;
        e(b2);
    }

    public final int b() {
        return cy.a.getIntVolatile(this, b);
    }

    public final void c(l74 l74Var) {
        synchronized (this) {
            if (l74Var.b() != null) {
                d(l74Var.b);
            }
        }
    }

    public final defpackage.l74 d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.szb.d(int):l74");
    }

    public final void e(int i) {
        while (i > 0) {
            l74[] l74VarArr = this.a;
            l74VarArr.getClass();
            int i2 = (i - 1) / 2;
            l74 l74Var = l74VarArr[i2];
            l74Var.getClass();
            l74 l74Var2 = l74VarArr[i];
            l74Var2.getClass();
            if (l74Var.compareTo(l74Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        l74[] l74VarArr = this.a;
        l74VarArr.getClass();
        l74 l74Var = l74VarArr[i2];
        l74Var.getClass();
        l74 l74Var2 = l74VarArr[i];
        l74Var2.getClass();
        l74VarArr[i] = l74Var;
        l74VarArr[i2] = l74Var2;
        l74Var.b = i;
        l74Var2.b = i2;
    }
}
