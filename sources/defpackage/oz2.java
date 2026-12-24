package defpackage;

import sun.misc.Unsafe;
public abstract class oz2 extends yg0 {
    private final a03 _context;
    private transient nz2 intercepted;

    public oz2(defpackage.nz2 r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oz2.<init>(nz2):void");
    }

    @Override
    public a03 getContext() {
        a03 a03Var = this._context;
        a03Var.getClass();
        return a03Var;
    }

    public final nz2 intercepted() {
        nz2 nz2Var;
        nz2 nz2Var2 = this.intercepted;
        if (nz2Var2 == null) {
            d03 d03Var = (d03) getContext().get(bm2.b);
            if (d03Var != null) {
                nz2Var = new bs3(d03Var, this);
            } else {
                nz2Var = this;
            }
            this.intercepted = nz2Var;
            return nz2Var;
        }
        return nz2Var2;
    }

    @Override
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        gc1 gc1Var;
        nz2 nz2Var = this.intercepted;
        if (nz2Var != null && nz2Var != this) {
            yz2 yz2Var = getContext().get(bm2.b);
            yz2Var.getClass();
            d03 d03Var = (d03) yz2Var;
            bs3 bs3Var = (bs3) nz2Var;
            do {
                unsafe = cy.a;
                j = bs3.n;
            } while (unsafe.getObjectVolatile(bs3Var, j) == k88.b);
            Object objectVolatile = unsafe.getObjectVolatile(bs3Var, j);
            if (objectVolatile instanceof gc1) {
                gc1Var = (gc1) objectVolatile;
            } else {
                gc1Var = null;
            }
            if (gc1Var != null) {
                gc1Var.n();
            }
        }
        this.intercepted = gs2.b;
    }

    public oz2(nz2 nz2Var, a03 a03Var) {
        super(nz2Var);
        this._context = a03Var;
    }
}
