package defpackage;

import sun.misc.Unsafe;
public abstract class gy2 extends qg0 {
    private final sy2 _context;
    private transient fy2 intercepted;

    public gy2(defpackage.fy2 r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gy2.<init>(fy2):void");
    }

    @Override
    public sy2 getContext() {
        sy2 sy2Var = this._context;
        sy2Var.getClass();
        return sy2Var;
    }

    public final fy2 intercepted() {
        fy2 fy2Var;
        fy2 fy2Var2 = this.intercepted;
        if (fy2Var2 == null) {
            vy2 vy2Var = (vy2) getContext().get(yk2.b);
            if (vy2Var != null) {
                fy2Var = new fq3(vy2Var, this);
            } else {
                fy2Var = this;
            }
            this.intercepted = fy2Var;
            return fy2Var;
        }
        return fy2Var2;
    }

    @Override
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        xb1 xb1Var;
        fy2 fy2Var = this.intercepted;
        if (fy2Var != null && fy2Var != this) {
            qy2 qy2Var = getContext().get(yk2.b);
            qy2Var.getClass();
            vy2 vy2Var = (vy2) qy2Var;
            fq3 fq3Var = (fq3) fy2Var;
            do {
                unsafe = fy.a;
                j = fq3.n;
            } while (unsafe.getObjectVolatile(fq3Var, j) == tac.b);
            Object objectVolatile = unsafe.getObjectVolatile(fq3Var, j);
            if (objectVolatile instanceof xb1) {
                xb1Var = (xb1) objectVolatile;
            } else {
                xb1Var = null;
            }
            if (xb1Var != null) {
                xb1Var.n();
            }
        }
        this.intercepted = dr2.b;
    }

    public gy2(fy2 fy2Var, sy2 sy2Var) {
        super(fy2Var);
        this._context = sy2Var;
    }
}
