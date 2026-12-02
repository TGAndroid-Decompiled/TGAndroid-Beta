package defpackage;
public abstract class mz2 extends d2 implements hz2 {
    public static final lz2 b = new lz2(gl2.b, new kz2((byte) 0));

    public mz2() {
        super(gl2.b);
    }

    public void c(jz2 jz2Var, Runnable runnable) {
        pd3.d.c(jz2Var, runnable);
    }

    public boolean d(jz2 jz2Var) {
        return !(this instanceof qec);
    }

    public mz2 e(int i) {
        gze.a(i);
        return new k86(this, i);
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
        } else if (gl2.b != iz2Var) {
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
        } else if (gl2.b != iz2Var) {
            return this;
        }
        return x44.a;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + kb3.a(this);
    }
}
