package defpackage;
public abstract class rz2 extends d2 implements mz2 {
    public static final qz2 b = new qz2(ll2.b, new pz2((byte) 0));

    public rz2() {
        super(ll2.b);
    }

    public void c(oz2 oz2Var, Runnable runnable) {
        vd3.d.c(oz2Var, runnable);
    }

    public boolean d(oz2 oz2Var) {
        return !(this instanceof mgc);
    }

    public rz2 e(int i) {
        a1f.a(i);
        return new a96(this, i);
    }

    @Override
    public final mz2 get(nz2 nz2Var) {
        mz2 mz2Var;
        nz2Var.getClass();
        if (nz2Var instanceof qz2) {
            qz2 qz2Var = (qz2) nz2Var;
            nz2 nz2Var2 = this.a;
            if ((nz2Var2 != qz2Var && qz2Var.b != nz2Var2) || (mz2Var = (mz2) qz2Var.a.invoke(this)) == null) {
                return null;
            }
            return mz2Var;
        } else if (ll2.b != nz2Var) {
            return null;
        } else {
            return this;
        }
    }

    @Override
    public final oz2 minusKey(nz2 nz2Var) {
        nz2Var.getClass();
        if (nz2Var instanceof qz2) {
            qz2 qz2Var = (qz2) nz2Var;
            nz2 nz2Var2 = this.a;
            if (nz2Var2 != qz2Var && qz2Var.b != nz2Var2) {
                return this;
            }
            if (((mz2) qz2Var.a.invoke(this)) == null) {
                return this;
            }
        } else if (ll2.b != nz2Var) {
            return this;
        }
        return c54.a;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + pb3.a(this);
    }
}
