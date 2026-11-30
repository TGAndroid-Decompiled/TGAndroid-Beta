package defpackage;

import sun.misc.Unsafe;
public abstract class lx2 extends qf0 {
    private final xx2 _context;
    private transient kx2 intercepted;

    public lx2(defpackage.kx2 r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lx2.<init>(kx2):void");
    }

    @Override
    public xx2 getContext() {
        xx2 xx2Var = this._context;
        xx2Var.getClass();
        return xx2Var;
    }

    public final kx2 intercepted() {
        kx2 kx2Var;
        kx2 kx2Var2 = this.intercepted;
        if (kx2Var2 == null) {
            ay2 ay2Var = (ay2) getContext().get(ak2.b);
            if (ay2Var != null) {
                kx2Var = new lp3(ay2Var, this);
            } else {
                kx2Var = this;
            }
            this.intercepted = kx2Var;
            return kx2Var;
        }
        return kx2Var2;
    }

    @Override
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        xa1 xa1Var;
        kx2 kx2Var = this.intercepted;
        if (kx2Var != null && kx2Var != this) {
            vx2 vx2Var = getContext().get(ak2.b);
            vx2Var.getClass();
            ay2 ay2Var = (ay2) vx2Var;
            lp3 lp3Var = (lp3) kx2Var;
            do {
                unsafe = ex.a;
                j = lp3.n;
            } while (unsafe.getObjectVolatile(lp3Var, j) == pbc.b);
            Object objectVolatile = unsafe.getObjectVolatile(lp3Var, j);
            if (objectVolatile instanceof xa1) {
                xa1Var = (xa1) objectVolatile;
            } else {
                xa1Var = null;
            }
            if (xa1Var != null) {
                xa1Var.n();
            }
        }
        this.intercepted = hq2.b;
    }

    public lx2(kx2 kx2Var, xx2 xx2Var) {
        super(kx2Var);
        this._context = xx2Var;
    }
}
