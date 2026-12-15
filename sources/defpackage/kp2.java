package defpackage;

import java.io.Serializable;
public final class kp2 implements d03, Serializable {
    public final d03 a;
    public final b03 b;

    public kp2(b03 b03Var, d03 d03Var) {
        d03Var.getClass();
        this.a = d03Var;
        this.b = b03Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj instanceof kp2) {
                kp2 kp2Var = (kp2) obj;
                int i = 2;
                kp2 kp2Var2 = kp2Var;
                int i2 = 2;
                while (true) {
                    d03 d03Var = kp2Var2.a;
                    if (d03Var instanceof kp2) {
                        kp2Var2 = (kp2) d03Var;
                    } else {
                        kp2Var2 = null;
                    }
                    if (kp2Var2 == null) {
                        break;
                    }
                    i2++;
                }
                kp2 kp2Var3 = this;
                while (true) {
                    d03 d03Var2 = kp2Var3.a;
                    if (d03Var2 instanceof kp2) {
                        kp2Var3 = (kp2) d03Var2;
                    } else {
                        kp2Var3 = null;
                    }
                    if (kp2Var3 == null) {
                        break;
                    }
                    i++;
                }
                if (i2 == i) {
                    while (true) {
                        b03 b03Var = this.b;
                        if (!ey5.a(kp2Var.get(b03Var.getKey()), b03Var)) {
                            z = false;
                            break;
                        }
                        d03 d03Var3 = this.a;
                        if (d03Var3 instanceof kp2) {
                            this = (kp2) d03Var3;
                        } else {
                            d03Var3.getClass();
                            b03 b03Var2 = (b03) d03Var3;
                            z = ey5.a(kp2Var.get(b03Var2.getKey()), b03Var2);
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
    public final Object fold(Object obj, hw4 hw4Var) {
        return hw4Var.invoke(this.a.fold(obj, hw4Var), this.b);
    }

    @Override
    public final b03 get(c03 c03Var) {
        c03Var.getClass();
        while (true) {
            b03 b03Var = this.b.get(c03Var);
            if (b03Var != null) {
                return b03Var;
            }
            d03 d03Var = this.a;
            if (d03Var instanceof kp2) {
                this = (kp2) d03Var;
            } else {
                return d03Var.get(c03Var);
            }
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override
    public final d03 minusKey(c03 c03Var) {
        c03Var.getClass();
        b03 b03Var = this.b;
        b03 b03Var2 = b03Var.get(c03Var);
        d03 d03Var = this.a;
        if (b03Var2 != null) {
            return d03Var;
        }
        d03 minusKey = d03Var.minusKey(c03Var);
        if (minusKey == d03Var) {
            return this;
        }
        if (minusKey == v54.a) {
            return b03Var;
        }
        return new kp2(b03Var, minusKey);
    }

    @Override
    public final d03 plus(d03 d03Var) {
        d03Var.getClass();
        if (d03Var == v54.a) {
            return this;
        }
        return (d03) d03Var.fold(this, new jp2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new jp2((byte) 0))) + ']';
    }
}
