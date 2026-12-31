package defpackage;

import sun.misc.Unsafe;
public abstract class ix2 extends ih0 {
    private final ux2 _context;
    private transient hx2 intercepted;

    public ix2(defpackage.hx2 r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ix2.<init>(hx2):void");
    }

    @Override
    public ux2 getContext() {
        ux2 ux2Var = this._context;
        ux2Var.getClass();
        return ux2Var;
    }

    public final hx2 intercepted() {
        hx2 hx2Var;
        hx2 hx2Var2 = this.intercepted;
        if (hx2Var2 == null) {
            xx2 xx2Var = (xx2) getContext().get(bj5.b);
            if (xx2Var != null) {
                hx2Var = new yq3(xx2Var, this);
            } else {
                hx2Var = this;
            }
            this.intercepted = hx2Var;
            return hx2Var;
        }
        return hx2Var2;
    }

    @Override
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        xb1 xb1Var;
        hx2 hx2Var = this.intercepted;
        if (hx2Var != null && hx2Var != this) {
            sx2 sx2Var = getContext().get(bj5.b);
            sx2Var.getClass();
            xx2 xx2Var = (xx2) sx2Var;
            yq3 yq3Var = (yq3) hx2Var;
            do {
                unsafe = jy.a;
                j = yq3.n;
            } while (unsafe.getObjectVolatile(yq3Var, j) == pef.b);
            Object objectVolatile = unsafe.getObjectVolatile(yq3Var, j);
            if (objectVolatile instanceof xb1) {
                xb1Var = (xb1) objectVolatile;
            } else {
                xb1Var = null;
            }
            if (xb1Var != null) {
                xb1Var.n();
            }
        }
        this.intercepted = eq2.b;
    }

    public ix2(hx2 hx2Var, ux2 ux2Var) {
        super(hx2Var);
        this._context = ux2Var;
    }
}
