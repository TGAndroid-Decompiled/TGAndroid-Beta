package defpackage;

import java.io.Serializable;
public final class po2 implements kz2, Serializable {
    public final kz2 a;
    public final iz2 b;

    public po2(iz2 iz2Var, kz2 kz2Var) {
        kz2Var.getClass();
        this.a = kz2Var;
        this.b = iz2Var;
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
                    kz2 kz2Var = po2Var2.a;
                    if (kz2Var instanceof po2) {
                        po2Var2 = (po2) kz2Var;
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
                    kz2 kz2Var2 = po2Var3.a;
                    if (kz2Var2 instanceof po2) {
                        po2Var3 = (po2) kz2Var2;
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
                        iz2 iz2Var = this.b;
                        if (!qv5.a(po2Var.get(iz2Var.getKey()), iz2Var)) {
                            z = false;
                            break;
                        }
                        kz2 kz2Var3 = this.a;
                        if (kz2Var3 instanceof po2) {
                            this = (po2) kz2Var3;
                        } else {
                            kz2Var3.getClass();
                            iz2 iz2Var2 = (iz2) kz2Var3;
                            z = qv5.a(po2Var.get(iz2Var2.getKey()), iz2Var2);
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
    public final Object fold(Object obj, bv4 bv4Var) {
        return bv4Var.invoke(this.a.fold(obj, bv4Var), this.b);
    }

    @Override
    public final iz2 get(jz2 jz2Var) {
        jz2Var.getClass();
        while (true) {
            iz2 iz2Var = this.b.get(jz2Var);
            if (iz2Var != null) {
                return iz2Var;
            }
            kz2 kz2Var = this.a;
            if (kz2Var instanceof po2) {
                this = (po2) kz2Var;
            } else {
                return kz2Var.get(jz2Var);
            }
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override
    public final kz2 minusKey(jz2 jz2Var) {
        jz2Var.getClass();
        iz2 iz2Var = this.b;
        iz2 iz2Var2 = iz2Var.get(jz2Var);
        kz2 kz2Var = this.a;
        if (iz2Var2 != null) {
            return kz2Var;
        }
        kz2 minusKey = kz2Var.minusKey(jz2Var);
        if (minusKey == kz2Var) {
            return this;
        }
        if (minusKey == y44.a) {
            return iz2Var;
        }
        return new po2(iz2Var, minusKey);
    }

    @Override
    public final kz2 plus(kz2 kz2Var) {
        kz2Var.getClass();
        if (kz2Var == y44.a) {
            return this;
        }
        return (kz2) kz2Var.fold(this, new oo2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new oo2((byte) 0))) + ']';
    }
}
