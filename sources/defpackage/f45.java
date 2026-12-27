package defpackage;
public final class f45 {
    public final e45 a;
    public final int[] b;

    public f45(e45 e45Var, int[] iArr) {
        if (iArr.length != 0) {
            this.a = e45Var;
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
        lf8.d();
        throw null;
    }

    public final f45 a(f45 f45Var) {
        e45 e45Var = f45Var.a;
        e45 e45Var2 = this.a;
        if (e45Var2.equals(e45Var)) {
            if (d()) {
                return f45Var;
            }
            if (f45Var.d()) {
                return this;
            }
            int[] iArr = f45Var.b;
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
            return new f45(e45Var2, iArr3);
        }
        po6.j("GenericGFPolys do not have same GenericGF field");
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

    public final f45 e(int i) {
        e45 e45Var = this.a;
        if (i == 0) {
            return e45Var.c;
        }
        if (i == 1) {
            return this;
        }
        int d = e45Var.d(i);
        int[] iArr = this.b;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr2[i2] = e45Var.f(iArr[i2], d);
        }
        return new f45(e45Var, iArr2);
    }

    public final f45 f(f45 f45Var) {
        e45 e45Var = f45Var.a;
        e45 e45Var2 = this.a;
        if (e45Var2.equals(e45Var)) {
            if (!d() && !f45Var.d()) {
                int[] iArr = this.b;
                int length = iArr.length;
                int[] iArr2 = f45Var.b;
                int length2 = iArr2.length;
                int[] iArr3 = new int[(length + length2) - 1];
                for (int i = 0; i < length; i++) {
                    int i2 = iArr[i];
                    if (i2 != 0) {
                        int d = e45Var2.d(i2);
                        for (int i3 = 0; i3 < length2; i3++) {
                            int i4 = i + i3;
                            iArr3[i4] = iArr3[i4] ^ e45Var2.f(iArr2[i3], d);
                        }
                    }
                }
                return new f45(e45Var2, iArr3);
            }
            return e45Var2.c;
        }
        po6.j("GenericGFPolys do not have same GenericGF field");
        return null;
    }

    public final f45 g(int i, int i2) {
        if (i >= 0) {
            e45 e45Var = this.a;
            if (i2 == 0) {
                return e45Var.c;
            }
            int d = e45Var.d(i2);
            int[] iArr = this.b;
            int length = iArr.length;
            int[] iArr2 = new int[i + length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr2[i3] = e45Var.f(iArr[i3], d);
            }
            return new f45(e45Var, iArr2);
        }
        lf8.d();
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
