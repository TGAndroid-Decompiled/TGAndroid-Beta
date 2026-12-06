package defpackage;

import sun.misc.Unsafe;
public abstract class cz2 extends tg0 {
    private final oz2 _context;
    private transient bz2 intercepted;

    public cz2(defpackage.bz2 r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cz2.<init>(bz2):void");
    }

    @Override
    public oz2 getContext() {
        oz2 oz2Var = this._context;
        oz2Var.getClass();
        return oz2Var;
    }

    public final bz2 intercepted() {
        bz2 bz2Var;
        bz2 bz2Var2 = this.intercepted;
        if (bz2Var2 == null) {
            rz2 rz2Var = (rz2) getContext().get(ll2.b);
            if (rz2Var != null) {
                bz2Var = new fr3(rz2Var, this);
            } else {
                bz2Var = this;
            }
            this.intercepted = bz2Var;
            return bz2Var;
        }
        return bz2Var2;
    }

    @Override
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        bc1 bc1Var;
        bz2 bz2Var = this.intercepted;
        if (bz2Var != null && bz2Var != this) {
            mz2 mz2Var = getContext().get(ll2.b);
            mz2Var.getClass();
            rz2 rz2Var = (rz2) mz2Var;
            fr3 fr3Var = (fr3) bz2Var;
            do {
                unsafe = wx.a;
                j = fr3.n;
            } while (unsafe.getObjectVolatile(fr3Var, j) == nfc.b);
            Object objectVolatile = unsafe.getObjectVolatile(fr3Var, j);
            if (objectVolatile instanceof bc1) {
                bc1Var = (bc1) objectVolatile;
            } else {
                bc1Var = null;
            }
            if (bc1Var != null) {
                bc1Var.n();
            }
        }
        this.intercepted = sr2.b;
    }

    public cz2(bz2 bz2Var, oz2 oz2Var) {
        super(bz2Var);
        this._context = oz2Var;
    }
}
