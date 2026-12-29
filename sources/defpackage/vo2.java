package defpackage;

import java.io.Serializable;
public final class vo2 implements jz2, Serializable {
    public final jz2 a;
    public final hz2 b;

    public vo2(hz2 hz2Var, jz2 jz2Var) {
        jz2Var.getClass();
        this.a = jz2Var;
        this.b = hz2Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj instanceof vo2) {
                vo2 vo2Var = (vo2) obj;
                int i = 2;
                vo2 vo2Var2 = vo2Var;
                int i2 = 2;
                while (true) {
                    jz2 jz2Var = vo2Var2.a;
                    if (jz2Var instanceof vo2) {
                        vo2Var2 = (vo2) jz2Var;
                    } else {
                        vo2Var2 = null;
                    }
                    if (vo2Var2 == null) {
                        break;
                    }
                    i2++;
                }
                vo2 vo2Var3 = this;
                while (true) {
                    jz2 jz2Var2 = vo2Var3.a;
                    if (jz2Var2 instanceof vo2) {
                        vo2Var3 = (vo2) jz2Var2;
                    } else {
                        vo2Var3 = null;
                    }
                    if (vo2Var3 == null) {
                        break;
                    }
                    i++;
                }
                if (i2 == i) {
                    while (true) {
                        hz2 hz2Var = this.b;
                        if (!vy5.a(vo2Var.get(hz2Var.getKey()), hz2Var)) {
                            z = false;
                            break;
                        }
                        jz2 jz2Var3 = this.a;
                        if (jz2Var3 instanceof vo2) {
                            this = (vo2) jz2Var3;
                        } else {
                            jz2Var3.getClass();
                            hz2 hz2Var2 = (hz2) jz2Var3;
                            z = vy5.a(vo2Var.get(hz2Var2.getKey()), hz2Var2);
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
    public final Object fold(Object obj, lx4 lx4Var) {
        return lx4Var.invoke(this.a.fold(obj, lx4Var), this.b);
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
            if (jz2Var instanceof vo2) {
                this = (vo2) jz2Var;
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
        if (minusKey == a64.a) {
            return hz2Var;
        }
        return new vo2(hz2Var, minusKey);
    }

    @Override
    public final jz2 plus(jz2 jz2Var) {
        jz2Var.getClass();
        if (jz2Var == a64.a) {
            return this;
        }
        return (jz2) jz2Var.fold(this, new uo2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new uo2((byte) 0))) + ']';
    }
}
