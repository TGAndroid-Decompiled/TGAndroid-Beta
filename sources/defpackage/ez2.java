package defpackage;

import sun.misc.Unsafe;
public abstract class ez2 extends yg0 {
    private final qz2 _context;
    private transient dz2 intercepted;

    public ez2(defpackage.dz2 r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ez2.<init>(dz2):void");
    }

    @Override
    public qz2 getContext() {
        qz2 qz2Var = this._context;
        qz2Var.getClass();
        return qz2Var;
    }

    public final dz2 intercepted() {
        dz2 dz2Var;
        dz2 dz2Var2 = this.intercepted;
        if (dz2Var2 == null) {
            tz2 tz2Var = (tz2) getContext().get(pl2.b);
            if (tz2Var != null) {
                dz2Var = new hr3(tz2Var, this);
            } else {
                dz2Var = this;
            }
            this.intercepted = dz2Var;
            return dz2Var;
        }
        return dz2Var2;
    }

    @Override
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        gc1 gc1Var;
        dz2 dz2Var = this.intercepted;
        if (dz2Var != null && dz2Var != this) {
            oz2 oz2Var = getContext().get(pl2.b);
            oz2Var.getClass();
            tz2 tz2Var = (tz2) oz2Var;
            hr3 hr3Var = (hr3) dz2Var;
            do {
                unsafe = ay.a;
                j = hr3.n;
            } while (unsafe.getObjectVolatile(hr3Var, j) == vfc.b);
            Object objectVolatile = unsafe.getObjectVolatile(hr3Var, j);
            if (objectVolatile instanceof gc1) {
                gc1Var = (gc1) objectVolatile;
            } else {
                gc1Var = null;
            }
            if (gc1Var != null) {
                gc1Var.n();
            }
        }
        this.intercepted = wr2.b;
    }

    public ez2(dz2 dz2Var, qz2 qz2Var) {
        super(dz2Var);
        this._context = qz2Var;
    }
}
