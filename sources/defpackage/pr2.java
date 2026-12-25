package defpackage;

import java.io.Serializable;
public final class pr2 implements i23, Serializable {
    public final i23 a;
    public final g23 b;

    public pr2(g23 g23Var, i23 i23Var) {
        i23Var.getClass();
        this.a = i23Var;
        this.b = g23Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj instanceof pr2) {
                pr2 pr2Var = (pr2) obj;
                int i = 2;
                pr2 pr2Var2 = pr2Var;
                int i2 = 2;
                while (true) {
                    i23 i23Var = pr2Var2.a;
                    if (i23Var instanceof pr2) {
                        pr2Var2 = (pr2) i23Var;
                    } else {
                        pr2Var2 = null;
                    }
                    if (pr2Var2 == null) {
                        break;
                    }
                    i2++;
                }
                pr2 pr2Var3 = this;
                while (true) {
                    i23 i23Var2 = pr2Var3.a;
                    if (i23Var2 instanceof pr2) {
                        pr2Var3 = (pr2) i23Var2;
                    } else {
                        pr2Var3 = null;
                    }
                    if (pr2Var3 == null) {
                        break;
                    }
                    i++;
                }
                if (i2 == i) {
                    while (true) {
                        g23 g23Var = this.b;
                        if (!n46.a(pr2Var.get(g23Var.getKey()), g23Var)) {
                            z = false;
                            break;
                        }
                        i23 i23Var3 = this.a;
                        if (i23Var3 instanceof pr2) {
                            this = (pr2) i23Var3;
                        } else {
                            i23Var3.getClass();
                            g23 g23Var2 = (g23) i23Var3;
                            z = n46.a(pr2Var.get(g23Var2.getKey()), g23Var2);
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
    public final Object fold(Object obj, o15 o15Var) {
        return o15Var.invoke(this.a.fold(obj, o15Var), this.b);
    }

    @Override
    public final g23 get(h23 h23Var) {
        h23Var.getClass();
        while (true) {
            g23 g23Var = this.b.get(h23Var);
            if (g23Var != null) {
                return g23Var;
            }
            i23 i23Var = this.a;
            if (i23Var instanceof pr2) {
                this = (pr2) i23Var;
            } else {
                return i23Var.get(h23Var);
            }
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override
    public final i23 minusKey(h23 h23Var) {
        h23Var.getClass();
        g23 g23Var = this.b;
        g23 g23Var2 = g23Var.get(h23Var);
        i23 i23Var = this.a;
        if (g23Var2 != null) {
            return i23Var;
        }
        i23 minusKey = i23Var.minusKey(h23Var);
        if (minusKey == i23Var) {
            return this;
        }
        if (minusKey == t94.a) {
            return g23Var;
        }
        return new pr2(g23Var, minusKey);
    }

    @Override
    public final i23 plus(i23 i23Var) {
        i23Var.getClass();
        if (i23Var == t94.a) {
            return this;
        }
        return (i23) i23Var.fold(this, new or2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new or2((byte) 0))) + ']';
    }
}
