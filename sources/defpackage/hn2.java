package defpackage;

import java.io.Serializable;
public final class hn2 implements ux2, Serializable {
    public final ux2 a;
    public final sx2 b;

    public hn2(sx2 sx2Var, ux2 ux2Var) {
        ux2Var.getClass();
        this.a = ux2Var;
        this.b = sx2Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj instanceof hn2) {
                hn2 hn2Var = (hn2) obj;
                int i = 2;
                hn2 hn2Var2 = hn2Var;
                int i2 = 2;
                while (true) {
                    ux2 ux2Var = hn2Var2.a;
                    if (ux2Var instanceof hn2) {
                        hn2Var2 = (hn2) ux2Var;
                    } else {
                        hn2Var2 = null;
                    }
                    if (hn2Var2 == null) {
                        break;
                    }
                    i2++;
                }
                hn2 hn2Var3 = this;
                while (true) {
                    ux2 ux2Var2 = hn2Var3.a;
                    if (ux2Var2 instanceof hn2) {
                        hn2Var3 = (hn2) ux2Var2;
                    } else {
                        hn2Var3 = null;
                    }
                    if (hn2Var3 == null) {
                        break;
                    }
                    i++;
                }
                if (i2 == i) {
                    while (true) {
                        sx2 sx2Var = this.b;
                        if (!lv5.a(hn2Var.get(sx2Var.getKey()), sx2Var)) {
                            z = false;
                            break;
                        }
                        ux2 ux2Var3 = this.a;
                        if (ux2Var3 instanceof hn2) {
                            this = (hn2) ux2Var3;
                        } else {
                            ux2Var3.getClass();
                            sx2 sx2Var2 = (sx2) ux2Var3;
                            z = lv5.a(hn2Var.get(sx2Var2.getKey()), sx2Var2);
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
    public final Object fold(Object obj, vu4 vu4Var) {
        return vu4Var.invoke(this.a.fold(obj, vu4Var), this.b);
    }

    @Override
    public final sx2 get(tx2 tx2Var) {
        tx2Var.getClass();
        while (true) {
            sx2 sx2Var = this.b.get(tx2Var);
            if (sx2Var != null) {
                return sx2Var;
            }
            ux2 ux2Var = this.a;
            if (ux2Var instanceof hn2) {
                this = (hn2) ux2Var;
            } else {
                return ux2Var.get(tx2Var);
            }
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override
    public final ux2 minusKey(tx2 tx2Var) {
        tx2Var.getClass();
        sx2 sx2Var = this.b;
        sx2 sx2Var2 = sx2Var.get(tx2Var);
        ux2 ux2Var = this.a;
        if (sx2Var2 != null) {
            return ux2Var;
        }
        ux2 minusKey = ux2Var.minusKey(tx2Var);
        if (minusKey == ux2Var) {
            return this;
        }
        if (minusKey == c44.a) {
            return sx2Var;
        }
        return new hn2(sx2Var, minusKey);
    }

    @Override
    public final ux2 plus(ux2 ux2Var) {
        ux2Var.getClass();
        if (ux2Var == c44.a) {
            return this;
        }
        return (ux2) ux2Var.fold(this, new gn2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new gn2((byte) 0))) + ']';
    }
}
