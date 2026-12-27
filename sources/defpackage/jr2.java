package defpackage;

import java.io.Serializable;
public final class jr2 implements c23, Serializable {
    public final c23 a;
    public final a23 b;

    public jr2(a23 a23Var, c23 c23Var) {
        c23Var.getClass();
        this.a = c23Var;
        this.b = a23Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj instanceof jr2) {
                jr2 jr2Var = (jr2) obj;
                int i = 2;
                jr2 jr2Var2 = jr2Var;
                int i2 = 2;
                while (true) {
                    c23 c23Var = jr2Var2.a;
                    if (c23Var instanceof jr2) {
                        jr2Var2 = (jr2) c23Var;
                    } else {
                        jr2Var2 = null;
                    }
                    if (jr2Var2 == null) {
                        break;
                    }
                    i2++;
                }
                jr2 jr2Var3 = this;
                while (true) {
                    c23 c23Var2 = jr2Var3.a;
                    if (c23Var2 instanceof jr2) {
                        jr2Var3 = (jr2) c23Var2;
                    } else {
                        jr2Var3 = null;
                    }
                    if (jr2Var3 == null) {
                        break;
                    }
                    i++;
                }
                if (i2 == i) {
                    while (true) {
                        a23 a23Var = this.b;
                        if (!i46.a(jr2Var.get(a23Var.getKey()), a23Var)) {
                            z = false;
                            break;
                        }
                        c23 c23Var3 = this.a;
                        if (c23Var3 instanceof jr2) {
                            this = (jr2) c23Var3;
                        } else {
                            c23Var3.getClass();
                            a23 a23Var2 = (a23) c23Var3;
                            z = i46.a(jr2Var.get(a23Var2.getKey()), a23Var2);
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
    public final Object fold(Object obj, k15 k15Var) {
        return k15Var.invoke(this.a.fold(obj, k15Var), this.b);
    }

    @Override
    public final a23 get(b23 b23Var) {
        b23Var.getClass();
        while (true) {
            a23 a23Var = this.b.get(b23Var);
            if (a23Var != null) {
                return a23Var;
            }
            c23 c23Var = this.a;
            if (c23Var instanceof jr2) {
                this = (jr2) c23Var;
            } else {
                return c23Var.get(b23Var);
            }
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override
    public final c23 minusKey(b23 b23Var) {
        b23Var.getClass();
        a23 a23Var = this.b;
        a23 a23Var2 = a23Var.get(b23Var);
        c23 c23Var = this.a;
        if (a23Var2 != null) {
            return c23Var;
        }
        c23 minusKey = c23Var.minusKey(b23Var);
        if (minusKey == c23Var) {
            return this;
        }
        if (minusKey == p94.a) {
            return a23Var;
        }
        return new jr2(a23Var, minusKey);
    }

    @Override
    public final c23 plus(c23 c23Var) {
        c23Var.getClass();
        if (c23Var == p94.a) {
            return this;
        }
        return (c23) c23Var.fold(this, new ir2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new ir2((byte) 0))) + ']';
    }
}
