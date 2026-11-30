package defpackage;

import java.io.Serializable;
public final class hn2 implements vx2, Serializable {
    public final vx2 a;
    public final tx2 b;

    public hn2(tx2 tx2Var, vx2 vx2Var) {
        vx2Var.getClass();
        this.a = vx2Var;
        this.b = tx2Var;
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
                    vx2 vx2Var = hn2Var2.a;
                    if (vx2Var instanceof hn2) {
                        hn2Var2 = (hn2) vx2Var;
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
                    vx2 vx2Var2 = hn2Var3.a;
                    if (vx2Var2 instanceof hn2) {
                        hn2Var3 = (hn2) vx2Var2;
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
                        tx2 tx2Var = this.b;
                        if (!us5.a(hn2Var.get(tx2Var.getKey()), tx2Var)) {
                            z = false;
                            break;
                        }
                        vx2 vx2Var3 = this.a;
                        if (vx2Var3 instanceof hn2) {
                            this = (hn2) vx2Var3;
                        } else {
                            vx2Var3.getClass();
                            tx2 tx2Var2 = (tx2) vx2Var3;
                            z = us5.a(hn2Var.get(tx2Var2.getKey()), tx2Var2);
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
    public final Object fold(Object obj, ft4 ft4Var) {
        return ft4Var.invoke(this.a.fold(obj, ft4Var), this.b);
    }

    @Override
    public final tx2 get(ux2 ux2Var) {
        ux2Var.getClass();
        while (true) {
            tx2 tx2Var = this.b.get(ux2Var);
            if (tx2Var != null) {
                return tx2Var;
            }
            vx2 vx2Var = this.a;
            if (vx2Var instanceof hn2) {
                this = (hn2) vx2Var;
            } else {
                return vx2Var.get(ux2Var);
            }
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override
    public final vx2 minusKey(ux2 ux2Var) {
        ux2Var.getClass();
        tx2 tx2Var = this.b;
        tx2 tx2Var2 = tx2Var.get(ux2Var);
        vx2 vx2Var = this.a;
        if (tx2Var2 != null) {
            return vx2Var;
        }
        vx2 minusKey = vx2Var.minusKey(ux2Var);
        if (minusKey == vx2Var) {
            return this;
        }
        if (minusKey == d34.a) {
            return tx2Var;
        }
        return new hn2(tx2Var, minusKey);
    }

    @Override
    public final vx2 plus(vx2 vx2Var) {
        vx2Var.getClass();
        if (vx2Var == d34.a) {
            return this;
        }
        return (vx2) vx2Var.fold(this, new gn2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new gn2((byte) 0))) + ']';
    }
}
