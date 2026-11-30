package defpackage;

import sun.misc.Unsafe;
public abstract class jx2 extends qf0 {
    private final vx2 _context;
    private transient ix2 intercepted;

    public jx2(defpackage.ix2 r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jx2.<init>(ix2):void");
    }

    @Override
    public vx2 getContext() {
        vx2 vx2Var = this._context;
        vx2Var.getClass();
        return vx2Var;
    }

    public final ix2 intercepted() {
        ix2 ix2Var;
        ix2 ix2Var2 = this.intercepted;
        if (ix2Var2 == null) {
            yx2 yx2Var = (yx2) getContext().get(zj2.b);
            if (yx2Var != null) {
                ix2Var = new ip3(yx2Var, this);
            } else {
                ix2Var = this;
            }
            this.intercepted = ix2Var;
            return ix2Var;
        }
        return ix2Var2;
    }

    @Override
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        xa1 xa1Var;
        ix2 ix2Var = this.intercepted;
        if (ix2Var != null && ix2Var != this) {
            tx2 tx2Var = getContext().get(zj2.b);
            tx2Var.getClass();
            yx2 yx2Var = (yx2) tx2Var;
            ip3 ip3Var = (ip3) ix2Var;
            do {
                unsafe = ex.a;
                j = ip3.n;
            } while (unsafe.getObjectVolatile(ip3Var, j) == iac.b);
            Object objectVolatile = unsafe.getObjectVolatile(ip3Var, j);
            if (objectVolatile instanceof xa1) {
                xa1Var = (xa1) objectVolatile;
            } else {
                xa1Var = null;
            }
            if (xa1Var != null) {
                xa1Var.n();
            }
        }
        this.intercepted = gq2.b;
    }

    public jx2(ix2 ix2Var, vx2 vx2Var) {
        super(ix2Var);
        this._context = vx2Var;
    }
}
