package defpackage;

import java.io.Serializable;
public final class fo2 implements sy2, Serializable {
    public final sy2 a;
    public final qy2 b;

    public fo2(qy2 qy2Var, sy2 sy2Var) {
        sy2Var.getClass();
        this.a = sy2Var;
        this.b = qy2Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj instanceof fo2) {
                fo2 fo2Var = (fo2) obj;
                int i = 2;
                fo2 fo2Var2 = fo2Var;
                int i2 = 2;
                while (true) {
                    sy2 sy2Var = fo2Var2.a;
                    if (sy2Var instanceof fo2) {
                        fo2Var2 = (fo2) sy2Var;
                    } else {
                        fo2Var2 = null;
                    }
                    if (fo2Var2 == null) {
                        break;
                    }
                    i2++;
                }
                fo2 fo2Var3 = this;
                while (true) {
                    sy2 sy2Var2 = fo2Var3.a;
                    if (sy2Var2 instanceof fo2) {
                        fo2Var3 = (fo2) sy2Var2;
                    } else {
                        fo2Var3 = null;
                    }
                    if (fo2Var3 == null) {
                        break;
                    }
                    i++;
                }
                if (i2 == i) {
                    while (true) {
                        qy2 qy2Var = this.b;
                        if (!pt5.a(fo2Var.get(qy2Var.getKey()), qy2Var)) {
                            z = false;
                            break;
                        }
                        sy2 sy2Var3 = this.a;
                        if (sy2Var3 instanceof fo2) {
                            this = (fo2) sy2Var3;
                        } else {
                            sy2Var3.getClass();
                            qy2 qy2Var2 = (qy2) sy2Var3;
                            z = pt5.a(fo2Var.get(qy2Var2.getKey()), qy2Var2);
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
    public final Object fold(Object obj, kt4 kt4Var) {
        return kt4Var.invoke(this.a.fold(obj, kt4Var), this.b);
    }

    @Override
    public final qy2 get(ry2 ry2Var) {
        ry2Var.getClass();
        while (true) {
            qy2 qy2Var = this.b.get(ry2Var);
            if (qy2Var != null) {
                return qy2Var;
            }
            sy2 sy2Var = this.a;
            if (sy2Var instanceof fo2) {
                this = (fo2) sy2Var;
            } else {
                return sy2Var.get(ry2Var);
            }
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override
    public final sy2 minusKey(ry2 ry2Var) {
        ry2Var.getClass();
        qy2 qy2Var = this.b;
        qy2 qy2Var2 = qy2Var.get(ry2Var);
        sy2 sy2Var = this.a;
        if (qy2Var2 != null) {
            return sy2Var;
        }
        sy2 minusKey = sy2Var.minusKey(ry2Var);
        if (minusKey == sy2Var) {
            return this;
        }
        if (minusKey == z34.a) {
            return qy2Var;
        }
        return new fo2(qy2Var, minusKey);
    }

    @Override
    public final sy2 plus(sy2 sy2Var) {
        sy2Var.getClass();
        if (sy2Var == z34.a) {
            return this;
        }
        return (sy2) sy2Var.fold(this, new eo2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new eo2((byte) 0))) + ']';
    }
}
