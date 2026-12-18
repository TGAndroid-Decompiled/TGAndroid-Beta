package defpackage;

import java.io.Serializable;
public final class oq2 implements i13, Serializable {
    public final i13 a;
    public final g13 b;

    public oq2(g13 g13Var, i13 i13Var) {
        i13Var.getClass();
        this.a = i13Var;
        this.b = g13Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj instanceof oq2) {
                oq2 oq2Var = (oq2) obj;
                int i = 2;
                oq2 oq2Var2 = oq2Var;
                int i2 = 2;
                while (true) {
                    i13 i13Var = oq2Var2.a;
                    if (i13Var instanceof oq2) {
                        oq2Var2 = (oq2) i13Var;
                    } else {
                        oq2Var2 = null;
                    }
                    if (oq2Var2 == null) {
                        break;
                    }
                    i2++;
                }
                oq2 oq2Var3 = this;
                while (true) {
                    i13 i13Var2 = oq2Var3.a;
                    if (i13Var2 instanceof oq2) {
                        oq2Var3 = (oq2) i13Var2;
                    } else {
                        oq2Var3 = null;
                    }
                    if (oq2Var3 == null) {
                        break;
                    }
                    i++;
                }
                if (i2 == i) {
                    while (true) {
                        g13 g13Var = this.b;
                        if (!j36.a(oq2Var.get(g13Var.getKey()), g13Var)) {
                            z = false;
                            break;
                        }
                        i13 i13Var3 = this.a;
                        if (i13Var3 instanceof oq2) {
                            this = (oq2) i13Var3;
                        } else {
                            i13Var3.getClass();
                            g13 g13Var2 = (g13) i13Var3;
                            z = j36.a(oq2Var.get(g13Var2.getKey()), g13Var2);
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
    public final Object fold(Object obj, l05 l05Var) {
        return l05Var.invoke(this.a.fold(obj, l05Var), this.b);
    }

    @Override
    public final g13 get(h13 h13Var) {
        h13Var.getClass();
        while (true) {
            g13 g13Var = this.b.get(h13Var);
            if (g13Var != null) {
                return g13Var;
            }
            i13 i13Var = this.a;
            if (i13Var instanceof oq2) {
                this = (oq2) i13Var;
            } else {
                return i13Var.get(h13Var);
            }
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override
    public final i13 minusKey(h13 h13Var) {
        h13Var.getClass();
        g13 g13Var = this.b;
        g13 g13Var2 = g13Var.get(h13Var);
        i13 i13Var = this.a;
        if (g13Var2 != null) {
            return i13Var;
        }
        i13 minusKey = i13Var.minusKey(h13Var);
        if (minusKey == i13Var) {
            return this;
        }
        if (minusKey == o84.a) {
            return g13Var;
        }
        return new oq2(g13Var, minusKey);
    }

    @Override
    public final i13 plus(i13 i13Var) {
        i13Var.getClass();
        if (i13Var == o84.a) {
            return this;
        }
        return (i13) i13Var.fold(this, new nq2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new nq2((byte) 0))) + ']';
    }
}
