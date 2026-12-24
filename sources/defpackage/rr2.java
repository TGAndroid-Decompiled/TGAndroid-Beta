package defpackage;

import java.io.Serializable;
public final class rr2 implements k23, Serializable {
    public final k23 a;
    public final i23 b;

    public rr2(i23 i23Var, k23 k23Var) {
        k23Var.getClass();
        this.a = k23Var;
        this.b = i23Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj instanceof rr2) {
                rr2 rr2Var = (rr2) obj;
                int i = 2;
                rr2 rr2Var2 = rr2Var;
                int i2 = 2;
                while (true) {
                    k23 k23Var = rr2Var2.a;
                    if (k23Var instanceof rr2) {
                        rr2Var2 = (rr2) k23Var;
                    } else {
                        rr2Var2 = null;
                    }
                    if (rr2Var2 == null) {
                        break;
                    }
                    i2++;
                }
                rr2 rr2Var3 = this;
                while (true) {
                    k23 k23Var2 = rr2Var3.a;
                    if (k23Var2 instanceof rr2) {
                        rr2Var3 = (rr2) k23Var2;
                    } else {
                        rr2Var3 = null;
                    }
                    if (rr2Var3 == null) {
                        break;
                    }
                    i++;
                }
                if (i2 == i) {
                    while (true) {
                        i23 i23Var = this.b;
                        if (!q46.a(rr2Var.get(i23Var.getKey()), i23Var)) {
                            z = false;
                            break;
                        }
                        k23 k23Var3 = this.a;
                        if (k23Var3 instanceof rr2) {
                            this = (rr2) k23Var3;
                        } else {
                            k23Var3.getClass();
                            i23 i23Var2 = (i23) k23Var3;
                            z = q46.a(rr2Var.get(i23Var2.getKey()), i23Var2);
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
    public final Object fold(Object obj, q15 q15Var) {
        return q15Var.invoke(this.a.fold(obj, q15Var), this.b);
    }

    @Override
    public final i23 get(j23 j23Var) {
        j23Var.getClass();
        while (true) {
            i23 i23Var = this.b.get(j23Var);
            if (i23Var != null) {
                return i23Var;
            }
            k23 k23Var = this.a;
            if (k23Var instanceof rr2) {
                this = (rr2) k23Var;
            } else {
                return k23Var.get(j23Var);
            }
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override
    public final k23 minusKey(j23 j23Var) {
        j23Var.getClass();
        i23 i23Var = this.b;
        i23 i23Var2 = i23Var.get(j23Var);
        k23 k23Var = this.a;
        if (i23Var2 != null) {
            return k23Var;
        }
        k23 minusKey = k23Var.minusKey(j23Var);
        if (minusKey == k23Var) {
            return this;
        }
        if (minusKey == v94.a) {
            return i23Var;
        }
        return new rr2(i23Var, minusKey);
    }

    @Override
    public final k23 plus(k23 k23Var) {
        k23Var.getClass();
        if (k23Var == v94.a) {
            return this;
        }
        return (k23) k23Var.fold(this, new qr2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new qr2((byte) 0))) + ']';
    }
}
