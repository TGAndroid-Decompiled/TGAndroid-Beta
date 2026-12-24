package defpackage;

import java.io.Serializable;
public final class ip2 implements a03, Serializable {
    public final a03 a;
    public final yz2 b;

    public ip2(yz2 yz2Var, a03 a03Var) {
        a03Var.getClass();
        this.a = a03Var;
        this.b = yz2Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj instanceof ip2) {
                ip2 ip2Var = (ip2) obj;
                int i = 2;
                ip2 ip2Var2 = ip2Var;
                int i2 = 2;
                while (true) {
                    a03 a03Var = ip2Var2.a;
                    if (a03Var instanceof ip2) {
                        ip2Var2 = (ip2) a03Var;
                    } else {
                        ip2Var2 = null;
                    }
                    if (ip2Var2 == null) {
                        break;
                    }
                    i2++;
                }
                ip2 ip2Var3 = this;
                while (true) {
                    a03 a03Var2 = ip2Var3.a;
                    if (a03Var2 instanceof ip2) {
                        ip2Var3 = (ip2) a03Var2;
                    } else {
                        ip2Var3 = null;
                    }
                    if (ip2Var3 == null) {
                        break;
                    }
                    i++;
                }
                if (i2 == i) {
                    while (true) {
                        yz2 yz2Var = this.b;
                        if (!ry5.a(ip2Var.get(yz2Var.getKey()), yz2Var)) {
                            z = false;
                            break;
                        }
                        a03 a03Var3 = this.a;
                        if (a03Var3 instanceof ip2) {
                            this = (ip2) a03Var3;
                        } else {
                            a03Var3.getClass();
                            yz2 yz2Var2 = (yz2) a03Var3;
                            z = ry5.a(ip2Var.get(yz2Var2.getKey()), yz2Var2);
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
    public final Object fold(Object obj, ow4 ow4Var) {
        return ow4Var.invoke(this.a.fold(obj, ow4Var), this.b);
    }

    @Override
    public final yz2 get(zz2 zz2Var) {
        zz2Var.getClass();
        while (true) {
            yz2 yz2Var = this.b.get(zz2Var);
            if (yz2Var != null) {
                return yz2Var;
            }
            a03 a03Var = this.a;
            if (a03Var instanceof ip2) {
                this = (ip2) a03Var;
            } else {
                return a03Var.get(zz2Var);
            }
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override
    public final a03 minusKey(zz2 zz2Var) {
        zz2Var.getClass();
        yz2 yz2Var = this.b;
        yz2 yz2Var2 = yz2Var.get(zz2Var);
        a03 a03Var = this.a;
        if (yz2Var2 != null) {
            return a03Var;
        }
        a03 minusKey = a03Var.minusKey(zz2Var);
        if (minusKey == a03Var) {
            return this;
        }
        if (minusKey == t54.a) {
            return yz2Var;
        }
        return new ip2(yz2Var, minusKey);
    }

    @Override
    public final a03 plus(a03 a03Var) {
        a03Var.getClass();
        if (a03Var == t54.a) {
            return this;
        }
        return (a03) a03Var.fold(this, new hp2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new hp2((byte) 0))) + ']';
    }
}
