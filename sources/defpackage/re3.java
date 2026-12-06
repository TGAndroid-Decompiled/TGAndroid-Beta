package defpackage;
public final class re3 {
    public final String a;
    public int b;
    public long c;
    public final j47 d;
    public boolean e;
    public boolean f;
    public final se3 g;

    public re3(se3 se3Var, String str, int i, j47 j47Var) {
        long j;
        this.g = se3Var;
        this.a = str;
        this.b = i;
        if (j47Var == null) {
            j = -1;
        } else {
            j = j47Var.d;
        }
        this.c = j;
        if (j47Var != null && j47Var.c()) {
            this.d = j47Var;
        }
    }

    public final boolean a(ik ikVar) {
        j47 j47Var = ikVar.d;
        uzb uzbVar = ikVar.b;
        if (j47Var == null) {
            if (this.b != ikVar.c) {
                return true;
            }
            return false;
        }
        long j = this.c;
        if (j != -1) {
            if (j47Var.d <= j) {
                j47 j47Var2 = this.d;
                if (j47Var2 != null) {
                    int i = j47Var2.b;
                    int b = uzbVar.b(j47Var.a);
                    int b2 = uzbVar.b(j47Var2.a);
                    if (j47Var.d >= j47Var2.d && b >= b2) {
                        if (b <= b2) {
                            if (j47Var.c()) {
                                int i2 = j47Var.b;
                                int i3 = j47Var.c;
                                if (i2 <= i) {
                                    if (i2 == i && i3 > j47Var2.c) {
                                        return true;
                                    }
                                    return false;
                                }
                                return true;
                            }
                            int i4 = j47Var.e;
                            if (i4 == -1 || i4 > i) {
                                return true;
                            }
                            return false;
                        }
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean b(defpackage.uzb r7, defpackage.uzb r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.re3.b(uzb, uzb):boolean");
    }
}
