package defpackage;
public final class i45 {
    public final h45 a;
    public final int[] b;

    public i45(h45 h45Var, int[] iArr) {
        if (iArr.length != 0) {
            this.a = h45Var;
            int length = iArr.length;
            int i = 1;
            if (length > 1 && iArr[0] == 0) {
                while (i < length && iArr[i] == 0) {
                    i++;
                }
                if (i == length) {
                    this.b = new int[]{0};
                    return;
                }
                int i2 = length - i;
                int[] iArr2 = new int[i2];
                this.b = iArr2;
                System.arraycopy(iArr, i, iArr2, 0, i2);
                return;
            }
            this.b = iArr;
            return;
        }
        qe8.d();
        throw null;
    }

    public final i45 a(i45 i45Var) {
        h45 h45Var = i45Var.a;
        h45 h45Var2 = this.a;
        if (h45Var2.equals(h45Var)) {
            if (e()) {
                return i45Var;
            }
            if (i45Var.e()) {
                return this;
            }
            int[] iArr = i45Var.b;
            int[] iArr2 = this.b;
            if (iArr2.length > iArr.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr.length];
            int length = iArr.length - iArr2.length;
            System.arraycopy(iArr, 0, iArr3, 0, length);
            for (int i = length; i < iArr.length; i++) {
                iArr3[i] = iArr2[i - length] ^ iArr[i];
            }
            return new i45(h45Var2, iArr3);
        }
        to6.k("GenericGFPolys do not have same GenericGF field");
        return null;
    }

    public final int b(int i) {
        if (i == 0) {
            return c(0);
        }
        int[] iArr = this.b;
        if (i == 1) {
            int i2 = 0;
            for (int i3 : iArr) {
                h45 h45Var = h45.h;
                i2 ^= i3;
            }
            return i2;
        }
        int i4 = iArr[0];
        int length = iArr.length;
        for (int i5 = 1; i5 < length; i5++) {
            i4 = this.a.c(i, i4) ^ iArr[i5];
        }
        return i4;
    }

    public final int c(int i) {
        int[] iArr = this.b;
        return iArr[(iArr.length - 1) - i];
    }

    public final int d() {
        return this.b.length - 1;
    }

    public final boolean e() {
        if (this.b[0] != 0) {
            return false;
        }
        return true;
    }

    public final i45 f(int i) {
        h45 h45Var = this.a;
        if (i == 0) {
            return h45Var.c;
        }
        if (i == 1) {
            return this;
        }
        int[] iArr = this.b;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr2[i2] = h45Var.c(iArr[i2], i);
        }
        return new i45(h45Var, iArr2);
    }

    public final i45 g(i45 i45Var) {
        h45 h45Var = i45Var.a;
        h45 h45Var2 = this.a;
        if (h45Var2.equals(h45Var)) {
            if (!e() && !i45Var.e()) {
                int[] iArr = this.b;
                int length = iArr.length;
                int[] iArr2 = i45Var.b;
                int length2 = iArr2.length;
                int[] iArr3 = new int[(length + length2) - 1];
                for (int i = 0; i < length; i++) {
                    int i2 = iArr[i];
                    for (int i3 = 0; i3 < length2; i3++) {
                        int i4 = i + i3;
                        iArr3[i4] = iArr3[i4] ^ h45Var2.c(i2, iArr2[i3]);
                    }
                }
                return new i45(h45Var2, iArr3);
            }
            return h45Var2.c;
        }
        to6.k("GenericGFPolys do not have same GenericGF field");
        return null;
    }

    public final i45 h(int i, int i2) {
        if (i >= 0) {
            h45 h45Var = this.a;
            if (i2 == 0) {
                return h45Var.c;
            }
            int[] iArr = this.b;
            int length = iArr.length;
            int[] iArr2 = new int[i + length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr2[i3] = h45Var.c(iArr[i3], i2);
            }
            return new i45(h45Var, iArr2);
        }
        qe8.d();
        return null;
    }

    public final String toString() {
        if (e()) {
            return "0";
        }
        StringBuilder sb = new StringBuilder(d() << 3);
        for (int d = d(); d >= 0; d--) {
            int c = c(d);
            if (c != 0) {
                if (c < 0) {
                    if (d == d()) {
                        sb.append("-");
                    } else {
                        sb.append(" - ");
                    }
                    c = -c;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (d == 0 || c != 1) {
                    h45 h45Var = this.a;
                    if (c != 0) {
                        int i = h45Var.b[c];
                        if (i == 0) {
                            sb.append('1');
                        } else if (i == 1) {
                            sb.append('a');
                        } else {
                            sb.append("a^");
                            sb.append(i);
                        }
                    } else {
                        h45Var.getClass();
                        qe8.d();
                        return null;
                    }
                }
                if (d != 0) {
                    if (d == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(d);
                    }
                }
            }
        }
        return sb.toString();
    }
}
