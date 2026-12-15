package defpackage;
public final class az4 {
    public final zy4 a;
    public final int[] b;

    public az4(zy4 zy4Var, int[] iArr) {
        if (iArr.length != 0) {
            this.a = zy4Var;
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
        fd8.h();
        throw null;
    }

    public final az4 a(az4 az4Var) {
        zy4 zy4Var = az4Var.a;
        zy4 zy4Var2 = this.a;
        if (zy4Var2.equals(zy4Var)) {
            if (e()) {
                return az4Var;
            }
            if (az4Var.e()) {
                return this;
            }
            int[] iArr = az4Var.b;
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
            return new az4(zy4Var2, iArr3);
        }
        ei6.j("GenericGFPolys do not have same GenericGF field");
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
                zy4 zy4Var = zy4.h;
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

    public final az4 f(int i) {
        zy4 zy4Var = this.a;
        if (i == 0) {
            return zy4Var.c;
        }
        if (i == 1) {
            return this;
        }
        int[] iArr = this.b;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr2[i2] = zy4Var.c(iArr[i2], i);
        }
        return new az4(zy4Var, iArr2);
    }

    public final az4 g(az4 az4Var) {
        zy4 zy4Var = az4Var.a;
        zy4 zy4Var2 = this.a;
        if (zy4Var2.equals(zy4Var)) {
            if (!e() && !az4Var.e()) {
                int[] iArr = this.b;
                int length = iArr.length;
                int[] iArr2 = az4Var.b;
                int length2 = iArr2.length;
                int[] iArr3 = new int[(length + length2) - 1];
                for (int i = 0; i < length; i++) {
                    int i2 = iArr[i];
                    for (int i3 = 0; i3 < length2; i3++) {
                        int i4 = i + i3;
                        iArr3[i4] = iArr3[i4] ^ zy4Var2.c(i2, iArr2[i3]);
                    }
                }
                return new az4(zy4Var2, iArr3);
            }
            return zy4Var2.c;
        }
        ei6.j("GenericGFPolys do not have same GenericGF field");
        return null;
    }

    public final az4 h(int i, int i2) {
        if (i >= 0) {
            zy4 zy4Var = this.a;
            if (i2 == 0) {
                return zy4Var.c;
            }
            int[] iArr = this.b;
            int length = iArr.length;
            int[] iArr2 = new int[i + length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr2[i3] = zy4Var.c(iArr[i3], i2);
            }
            return new az4(zy4Var, iArr2);
        }
        fd8.h();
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
                    zy4 zy4Var = this.a;
                    if (c != 0) {
                        int i = zy4Var.b[c];
                        if (i == 0) {
                            sb.append('1');
                        } else if (i == 1) {
                            sb.append('a');
                        } else {
                            sb.append("a^");
                            sb.append(i);
                        }
                    } else {
                        zy4Var.getClass();
                        fd8.h();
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
