package defpackage;

import java.io.Serializable;
public final class in2 implements xx2, Serializable {
    public final xx2 a;
    public final vx2 b;

    public in2(vx2 vx2Var, xx2 xx2Var) {
        xx2Var.getClass();
        this.a = xx2Var;
        this.b = vx2Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj instanceof in2) {
                in2 in2Var = (in2) obj;
                int i = 2;
                in2 in2Var2 = in2Var;
                int i2 = 2;
                while (true) {
                    xx2 xx2Var = in2Var2.a;
                    if (xx2Var instanceof in2) {
                        in2Var2 = (in2) xx2Var;
                    } else {
                        in2Var2 = null;
                    }
                    if (in2Var2 == null) {
                        break;
                    }
                    i2++;
                }
                in2 in2Var3 = this;
                while (true) {
                    xx2 xx2Var2 = in2Var3.a;
                    if (xx2Var2 instanceof in2) {
                        in2Var3 = (in2) xx2Var2;
                    } else {
                        in2Var3 = null;
                    }
                    if (in2Var3 == null) {
                        break;
                    }
                    i++;
                }
                if (i2 == i) {
                    while (true) {
                        vx2 vx2Var = this.b;
                        if (!xt5.a(in2Var.get(vx2Var.getKey()), vx2Var)) {
                            z = false;
                            break;
                        }
                        xx2 xx2Var3 = this.a;
                        if (xx2Var3 instanceof in2) {
                            this = (in2) xx2Var3;
                        } else {
                            xx2Var3.getClass();
                            vx2 vx2Var2 = (vx2) xx2Var3;
                            z = xt5.a(in2Var.get(vx2Var2.getKey()), vx2Var2);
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
    public final Object fold(Object obj, kt4 kt4Var) {
        return kt4Var.invoke(this.a.fold(obj, kt4Var), this.b);
    }

    @Override
    public final vx2 get(wx2 wx2Var) {
        wx2Var.getClass();
        while (true) {
            vx2 vx2Var = this.b.get(wx2Var);
            if (vx2Var != null) {
                return vx2Var;
            }
            xx2 xx2Var = this.a;
            if (xx2Var instanceof in2) {
                this = (in2) xx2Var;
            } else {
                return xx2Var.get(wx2Var);
            }
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override
    public final xx2 minusKey(wx2 wx2Var) {
        wx2Var.getClass();
        vx2 vx2Var = this.b;
        vx2 vx2Var2 = vx2Var.get(wx2Var);
        xx2 xx2Var = this.a;
        if (vx2Var2 != null) {
            return xx2Var;
        }
        xx2 minusKey = xx2Var.minusKey(wx2Var);
        if (minusKey == xx2Var) {
            return this;
        }
        if (minusKey == g34.a) {
            return vx2Var;
        }
        return new in2(vx2Var, minusKey);
    }

    @Override
    public final xx2 plus(xx2 xx2Var) {
        xx2Var.getClass();
        if (xx2Var == g34.a) {
            return this;
        }
        return (xx2) xx2Var.fold(this, new hn2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new hn2((byte) 0))) + ']';
    }
}
