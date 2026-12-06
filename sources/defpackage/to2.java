package defpackage;

import java.io.Serializable;
public final class to2 implements oz2, Serializable {
    public final oz2 a;
    public final mz2 b;

    public to2(mz2 mz2Var, oz2 oz2Var) {
        oz2Var.getClass();
        this.a = oz2Var;
        this.b = mz2Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj instanceof to2) {
                to2 to2Var = (to2) obj;
                int i = 2;
                to2 to2Var2 = to2Var;
                int i2 = 2;
                while (true) {
                    oz2 oz2Var = to2Var2.a;
                    if (oz2Var instanceof to2) {
                        to2Var2 = (to2) oz2Var;
                    } else {
                        to2Var2 = null;
                    }
                    if (to2Var2 == null) {
                        break;
                    }
                    i2++;
                }
                to2 to2Var3 = this;
                while (true) {
                    oz2 oz2Var2 = to2Var3.a;
                    if (oz2Var2 instanceof to2) {
                        to2Var3 = (to2) oz2Var2;
                    } else {
                        to2Var3 = null;
                    }
                    if (to2Var3 == null) {
                        break;
                    }
                    i++;
                }
                if (i2 == i) {
                    while (true) {
                        mz2 mz2Var = this.b;
                        if (!dw5.a(to2Var.get(mz2Var.getKey()), mz2Var)) {
                            z = false;
                            break;
                        }
                        oz2 oz2Var3 = this.a;
                        if (oz2Var3 instanceof to2) {
                            this = (to2) oz2Var3;
                        } else {
                            oz2Var3.getClass();
                            mz2 mz2Var2 = (mz2) oz2Var3;
                            z = dw5.a(to2Var.get(mz2Var2.getKey()), mz2Var2);
                            break;
                        }
                    }
                    if (z) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override
    public final Object fold(Object obj, ov4 ov4Var) {
        return ov4Var.invoke(this.a.fold(obj, ov4Var), this.b);
    }

    @Override
    public final mz2 get(nz2 nz2Var) {
        nz2Var.getClass();
        while (true) {
            mz2 mz2Var = this.b.get(nz2Var);
            if (mz2Var != null) {
                return mz2Var;
            }
            oz2 oz2Var = this.a;
            if (oz2Var instanceof to2) {
                this = (to2) oz2Var;
            } else {
                return oz2Var.get(nz2Var);
            }
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override
    public final oz2 minusKey(nz2 nz2Var) {
        nz2Var.getClass();
        mz2 mz2Var = this.b;
        mz2 mz2Var2 = mz2Var.get(nz2Var);
        oz2 oz2Var = this.a;
        if (mz2Var2 != null) {
            return oz2Var;
        }
        oz2 minusKey = oz2Var.minusKey(nz2Var);
        if (minusKey == oz2Var) {
            return this;
        }
        if (minusKey == c54.a) {
            return mz2Var;
        }
        return new to2(mz2Var, minusKey);
    }

    @Override
    public final oz2 plus(oz2 oz2Var) {
        oz2Var.getClass();
        if (oz2Var == c54.a) {
            return this;
        }
        return (oz2) oz2Var.fold(this, new so2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new so2((byte) 0))) + ']';
    }
}
