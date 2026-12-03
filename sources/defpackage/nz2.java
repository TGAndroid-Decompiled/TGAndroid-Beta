package defpackage;
public abstract class nz2 extends d2 implements iz2 {
    public static final mz2 b = new mz2(hl2.b, new lz2((byte) 0));

    public nz2() {
        super(hl2.b);
    }

    public void c(kz2 kz2Var, Runnable runnable) {
        qd3.d.c(kz2Var, runnable);
    }

    public boolean d(kz2 kz2Var) {
        return !(this instanceof qec);
    }

    public nz2 e(int i) {
        fze.a(i);
        return new l86(this, i);
    }

    @Override
    public final iz2 get(jz2 jz2Var) {
        iz2 iz2Var;
        jz2Var.getClass();
        if (jz2Var instanceof mz2) {
            mz2 mz2Var = (mz2) jz2Var;
            jz2 jz2Var2 = this.a;
            if ((jz2Var2 != mz2Var && mz2Var.b != jz2Var2) || (iz2Var = (iz2) mz2Var.a.invoke(this)) == null) {
                return null;
            }
            return iz2Var;
        } else if (hl2.b != jz2Var) {
            return null;
        } else {
            return this;
        }
    }

    @Override
    public final kz2 minusKey(jz2 jz2Var) {
        jz2Var.getClass();
        if (jz2Var instanceof mz2) {
            mz2 mz2Var = (mz2) jz2Var;
            jz2 jz2Var2 = this.a;
            if (jz2Var2 != mz2Var && mz2Var.b != jz2Var2) {
                return this;
            }
            if (((iz2) mz2Var.a.invoke(this)) == null) {
                return this;
            }
        } else if (hl2.b != jz2Var) {
            return this;
        }
        return y44.a;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + lb3.a(this);
    }
}
