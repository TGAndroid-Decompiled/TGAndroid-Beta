package defpackage;

import java.io.Serializable;
public final class po2 implements jz2, Serializable {
    public final jz2 a;
    public final hz2 b;

    public po2(hz2 hz2Var, jz2 jz2Var) {
        jz2Var.getClass();
        this.a = jz2Var;
        this.b = hz2Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj instanceof po2) {
                po2 po2Var = (po2) obj;
                int i = 2;
                po2 po2Var2 = po2Var;
                int i2 = 2;
                while (true) {
                    jz2 jz2Var = po2Var2.a;
                    if (jz2Var instanceof po2) {
                        po2Var2 = (po2) jz2Var;
                    } else {
                        po2Var2 = null;
                    }
                    if (po2Var2 == null) {
                        break;
                    }
                    i2++;
                }
                po2 po2Var3 = this;
                while (true) {
                    jz2 jz2Var2 = po2Var3.a;
                    if (jz2Var2 instanceof po2) {
                        po2Var3 = (po2) jz2Var2;
                    } else {
                        po2Var3 = null;
                    }
                    if (po2Var3 == null) {
                        break;
                    }
                    i++;
                }
                if (i2 == i) {
                    while (true) {
                        hz2 hz2Var = this.b;
                        if (!yv5.a(po2Var.get(hz2Var.getKey()), hz2Var)) {
                            z = false;
                            break;
                        }
                        jz2 jz2Var3 = this.a;
                        if (jz2Var3 instanceof po2) {
                            this = (po2) jz2Var3;
                        } else {
                            jz2Var3.getClass();
                            hz2 hz2Var2 = (hz2) jz2Var3;
                            z = yv5.a(po2Var.get(hz2Var2.getKey()), hz2Var2);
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
    public final Object fold(Object obj, jv4 jv4Var) {
        return jv4Var.invoke(this.a.fold(obj, jv4Var), this.b);
    }

    @Override
    public final hz2 get(iz2 iz2Var) {
        iz2Var.getClass();
        while (true) {
            hz2 hz2Var = this.b.get(iz2Var);
            if (hz2Var != null) {
                return hz2Var;
            }
            jz2 jz2Var = this.a;
            if (jz2Var instanceof po2) {
                this = (po2) jz2Var;
            } else {
                return jz2Var.get(iz2Var);
            }
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override
    public final jz2 minusKey(iz2 iz2Var) {
        iz2Var.getClass();
        hz2 hz2Var = this.b;
        hz2 hz2Var2 = hz2Var.get(iz2Var);
        jz2 jz2Var = this.a;
        if (hz2Var2 != null) {
            return jz2Var;
        }
        jz2 minusKey = jz2Var.minusKey(iz2Var);
        if (minusKey == jz2Var) {
            return this;
        }
        if (minusKey == y44.a) {
            return hz2Var;
        }
        return new po2(hz2Var, minusKey);
    }

    @Override
    public final jz2 plus(jz2 jz2Var) {
        jz2Var.getClass();
        if (jz2Var == y44.a) {
            return this;
        }
        return (jz2) jz2Var.fold(this, new oo2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new oo2((byte) 0))) + ']';
    }
}
