package defpackage;
public abstract class mz2 extends c2 implements hz2 {
    public static final lz2 b = new lz2(fm5.b, new kz2((byte) 0));

    public mz2() {
        super(fm5.b);
    }

    public void d(jz2 jz2Var, Runnable runnable) {
        ie3.d.d(jz2Var, runnable);
    }

    public boolean e(jz2 jz2Var) {
        return !(this instanceof j7f);
    }

    public mz2 f(int i) {
        nuh.a(i);
        return new lb6(this, i);
    }

    @Override
    public final hz2 get(iz2 iz2Var) {
        hz2 hz2Var;
        iz2Var.getClass();
        if (iz2Var instanceof lz2) {
            lz2 lz2Var = (lz2) iz2Var;
            iz2 iz2Var2 = this.a;
            if ((iz2Var2 != lz2Var && lz2Var.b != iz2Var2) || (hz2Var = (hz2) lz2Var.a.invoke(this)) == null) {
                return null;
            }
            return hz2Var;
        } else if (fm5.b != iz2Var) {
            return null;
        } else {
            return this;
        }
    }

    @Override
    public final jz2 minusKey(iz2 iz2Var) {
        iz2Var.getClass();
        if (iz2Var instanceof lz2) {
            lz2 lz2Var = (lz2) iz2Var;
            iz2 iz2Var2 = this.a;
            if (iz2Var2 != lz2Var && lz2Var.b != iz2Var2) {
                return this;
            }
            if (((hz2) lz2Var.a.invoke(this)) == null) {
                return this;
            }
        } else if (fm5.b != iz2Var) {
            return this;
        }
        return a64.a;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + mb3.a(this);
    }
}
