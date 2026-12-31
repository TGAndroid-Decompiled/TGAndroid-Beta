package defpackage;
public final class px4 {
    public final ox4 a;
    public final int[] b;

    public px4(ox4 ox4Var, int[] iArr) {
        if (iArr.length != 0) {
            this.a = ox4Var;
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
        h58.d();
        throw null;
    }

    public final px4 a(px4 px4Var) {
        ox4 ox4Var = px4Var.a;
        ox4 ox4Var2 = this.a;
        if (ox4Var2.equals(ox4Var)) {
            if (d()) {
                return px4Var;
            }
            if (px4Var.d()) {
                return this;
            }
            int[] iArr = px4Var.b;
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
            return new px4(ox4Var2, iArr3);
        }
        qf6.j("GenericGFPolys do not have same GenericGF field");
        return null;
    }

    public final int b(int i) {
        int[] iArr = this.b;
        return iArr[(iArr.length - 1) - i];
    }

    public final int c() {
        return this.b.length - 1;
    }

    public final boolean d() {
        if (this.b[0] != 0) {
            return false;
        }
        return true;
    }

    public final px4 e(int i) {
        ox4 ox4Var = this.a;
        if (i == 0) {
            return ox4Var.c;
        }
        if (i == 1) {
            return this;
        }
        int d = ox4Var.d(i);
        int[] iArr = this.b;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr2[i2] = ox4Var.f(iArr[i2], d);
        }
        return new px4(ox4Var, iArr2);
    }

    public final px4 f(px4 px4Var) {
        ox4 ox4Var = px4Var.a;
        ox4 ox4Var2 = this.a;
        if (ox4Var2.equals(ox4Var)) {
            if (!d() && !px4Var.d()) {
                int[] iArr = this.b;
                int length = iArr.length;
                int[] iArr2 = px4Var.b;
                int length2 = iArr2.length;
                int[] iArr3 = new int[(length + length2) - 1];
                for (int i = 0; i < length; i++) {
                    int i2 = iArr[i];
                    if (i2 != 0) {
                        int d = ox4Var2.d(i2);
                        for (int i3 = 0; i3 < length2; i3++) {
                            int i4 = i + i3;
                            iArr3[i4] = iArr3[i4] ^ ox4Var2.f(iArr2[i3], d);
                        }
                    }
                }
                return new px4(ox4Var2, iArr3);
            }
            return ox4Var2.c;
        }
        qf6.j("GenericGFPolys do not have same GenericGF field");
        return null;
    }

    public final px4 g(int i, int i2) {
        if (i >= 0) {
            ox4 ox4Var = this.a;
            if (i2 == 0) {
                return ox4Var.c;
            }
            int d = ox4Var.d(i2);
            int[] iArr = this.b;
            int length = iArr.length;
            int[] iArr2 = new int[i + length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr2[i3] = ox4Var.f(iArr[i3], d);
            }
            return new px4(ox4Var, iArr2);
        }
        h58.d();
        return null;
    }

    public final String toString() {
        if (d()) {
            return "0";
        }
        StringBuilder sb = new StringBuilder(c() << 3);
        for (int c = c(); c >= 0; c--) {
            int b = b(c);
            if (b != 0) {
                if (b < 0) {
                    if (c == c()) {
                        sb.append("-");
                    } else {
                        sb.append(" - ");
                    }
                    b = -b;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (c == 0 || b != 1) {
                    int d = this.a.d(b);
                    if (d == 0) {
                        sb.append('1');
                    } else if (d == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(d);
                    }
                }
                if (c != 0) {
                    if (c == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(c);
                    }
                }
            }
        }
        return sb.toString();
    }
}
