package defpackage;

import sun.misc.Unsafe;
public abstract class q13 extends hi0 {
    private final c23 _context;
    private transient p13 intercepted;

    public q13(defpackage.p13 r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q13.<init>(p13):void");
    }

    @Override
    public c23 getContext() {
        c23 c23Var = this._context;
        c23Var.getClass();
        return c23Var;
    }

    public final p13 intercepted() {
        p13 p13Var;
        p13 p13Var2 = this.intercepted;
        if (p13Var2 == null) {
            f23 f23Var = (f23) getContext().get(sr5.a);
            if (f23Var != null) {
                p13Var = new ov3(f23Var, this);
            } else {
                p13Var = this;
            }
            this.intercepted = p13Var;
            return p13Var;
        }
        return p13Var2;
    }

    @Override
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        td1 td1Var;
        p13 p13Var = this.intercepted;
        if (p13Var != null && p13Var != this) {
            a23 a23Var = getContext().get(sr5.a);
            a23Var.getClass();
            f23 f23Var = (f23) a23Var;
            ov3 ov3Var = (ov3) p13Var;
            do {
                unsafe = cz.a;
                j = ov3.n;
            } while (unsafe.getObjectVolatile(ov3Var, j) == ace.b);
            Object objectVolatile = unsafe.getObjectVolatile(ov3Var, j);
            if (objectVolatile instanceof td1) {
                td1Var = (td1) objectVolatile;
            } else {
                td1Var = null;
            }
            if (td1Var != null) {
                td1Var.n();
            }
        }
        this.intercepted = iu2.b;
    }

    public q13(p13 p13Var, c23 c23Var) {
        super(p13Var);
        this._context = c23Var;
    }
}
