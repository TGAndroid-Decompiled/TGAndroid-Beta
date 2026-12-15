package defpackage;

import sun.misc.Unsafe;
public abstract class rz2 extends yg0 {
    private final d03 _context;
    private transient qz2 intercepted;

    public rz2(defpackage.qz2 r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz2.<init>(qz2):void");
    }

    @Override
    public d03 getContext() {
        d03 d03Var = this._context;
        d03Var.getClass();
        return d03Var;
    }

    public final qz2 intercepted() {
        qz2 qz2Var;
        qz2 qz2Var2 = this.intercepted;
        if (qz2Var2 == null) {
            g03 g03Var = (g03) getContext().get(bm2.b);
            if (g03Var != null) {
                qz2Var = new xr3(g03Var, this);
            } else {
                qz2Var = this;
            }
            this.intercepted = qz2Var;
            return qz2Var;
        }
        return qz2Var2;
    }

    @Override
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        jc1 jc1Var;
        qz2 qz2Var = this.intercepted;
        if (qz2Var != null && qz2Var != this) {
            b03 b03Var = getContext().get(bm2.b);
            b03Var.getClass();
            g03 g03Var = (g03) b03Var;
            xr3 xr3Var = (xr3) qz2Var;
            do {
                unsafe = cy.a;
                j = xr3.n;
            } while (unsafe.getObjectVolatile(xr3Var, j) == vhc.b);
            Object objectVolatile = unsafe.getObjectVolatile(xr3Var, j);
            if (objectVolatile instanceof jc1) {
                jc1Var = (jc1) objectVolatile;
            } else {
                jc1Var = null;
            }
            if (jc1Var != null) {
                jc1Var.n();
            }
        }
        this.intercepted = is2.b;
    }

    public rz2(qz2 qz2Var, d03 d03Var) {
        super(qz2Var);
        this._context = d03Var;
    }
}
