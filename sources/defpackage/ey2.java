package defpackage;

import sun.misc.Unsafe;
public abstract class ey2 extends ag0 {
    private final qy2 _context;
    private transient dy2 intercepted;

    public ey2(defpackage.dy2 r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ey2.<init>(dy2):void");
    }

    @Override
    public qy2 getContext() {
        qy2 qy2Var = this._context;
        qy2Var.getClass();
        return qy2Var;
    }

    public final dy2 intercepted() {
        dy2 dy2Var;
        dy2 dy2Var2 = this.intercepted;
        if (dy2Var2 == null) {
            ty2 ty2Var = (ty2) getContext().get(tk2.b);
            if (ty2Var != null) {
                dy2Var = new eq3(ty2Var, this);
            } else {
                dy2Var = this;
            }
            this.intercepted = dy2Var;
            return dy2Var;
        }
        return dy2Var2;
    }

    @Override
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        jb1 jb1Var;
        dy2 dy2Var = this.intercepted;
        if (dy2Var != null && dy2Var != this) {
            oy2 oy2Var = getContext().get(tk2.b);
            oy2Var.getClass();
            ty2 ty2Var = (ty2) oy2Var;
            eq3 eq3Var = (eq3) dy2Var;
            do {
                unsafe = dx.a;
                j = eq3.n;
            } while (unsafe.getObjectVolatile(eq3Var, j) == rcc.b);
            Object objectVolatile = unsafe.getObjectVolatile(eq3Var, j);
            if (objectVolatile instanceof jb1) {
                jb1Var = (jb1) objectVolatile;
            } else {
                jb1Var = null;
            }
            if (jb1Var != null) {
                jb1Var.n();
            }
        }
        this.intercepted = ar2.b;
    }

    public ey2(dy2 dy2Var, qy2 qy2Var) {
        super(dy2Var);
        this._context = qy2Var;
    }
}
