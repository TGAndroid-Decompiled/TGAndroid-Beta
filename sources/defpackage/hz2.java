package defpackage;

import sun.misc.Unsafe;
public abstract class hz2 extends yg0 {
    private final tz2 _context;
    private transient gz2 intercepted;

    public hz2(defpackage.gz2 r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hz2.<init>(gz2):void");
    }

    @Override
    public tz2 getContext() {
        tz2 tz2Var = this._context;
        tz2Var.getClass();
        return tz2Var;
    }

    public final gz2 intercepted() {
        gz2 gz2Var;
        gz2 gz2Var2 = this.intercepted;
        if (gz2Var2 == null) {
            wz2 wz2Var = (wz2) getContext().get(pl2.b);
            if (wz2Var != null) {
                gz2Var = new ir3(wz2Var, this);
            } else {
                gz2Var = this;
            }
            this.intercepted = gz2Var;
            return gz2Var;
        }
        return gz2Var2;
    }

    @Override
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        gc1 gc1Var;
        gz2 gz2Var = this.intercepted;
        if (gz2Var != null && gz2Var != this) {
            rz2 rz2Var = getContext().get(pl2.b);
            rz2Var.getClass();
            wz2 wz2Var = (wz2) rz2Var;
            ir3 ir3Var = (ir3) gz2Var;
            do {
                unsafe = cy.a;
                j = ir3.n;
            } while (unsafe.getObjectVolatile(ir3Var, j) == hgc.b);
            Object objectVolatile = unsafe.getObjectVolatile(ir3Var, j);
            if (objectVolatile instanceof gc1) {
                gc1Var = (gc1) objectVolatile;
            } else {
                gc1Var = null;
            }
            if (gc1Var != null) {
                gc1Var.n();
            }
        }
        this.intercepted = xr2.b;
    }

    public hz2(gz2 gz2Var, tz2 tz2Var) {
        super(gz2Var);
        this._context = tz2Var;
    }
}
