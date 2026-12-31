package defpackage;
public final class od3 {
    public final String a;
    public int b;
    public long c;
    public final k37 d;
    public boolean e;
    public boolean f;
    public final pd3 g;

    public od3(pd3 pd3Var, String str, int i, k37 k37Var) {
        long j;
        this.g = pd3Var;
        this.a = str;
        this.b = i;
        if (k37Var == null) {
            j = -1;
        } else {
            j = k37Var.d;
        }
        this.c = j;
        if (k37Var != null && k37Var.c()) {
            this.d = k37Var;
        }
    }

    public final boolean a(cl clVar) {
        k37 k37Var = clVar.d;
        zye zyeVar = clVar.b;
        if (k37Var == null) {
            if (this.b != clVar.c) {
                return true;
            }
            return false;
        }
        long j = this.c;
        if (j != -1) {
            if (k37Var.d <= j) {
                k37 k37Var2 = this.d;
                if (k37Var2 != null) {
                    int i = k37Var2.b;
                    int b = zyeVar.b(k37Var.a);
                    int b2 = zyeVar.b(k37Var2.a);
                    if (k37Var.d >= k37Var2.d && b >= b2) {
                        if (b <= b2) {
                            if (k37Var.c()) {
                                int i2 = k37Var.b;
                                int i3 = k37Var.c;
                                if (i2 <= i) {
                                    if (i2 == i && i3 > k37Var2.c) {
                                        return true;
                                    }
                                    return false;
                                }
                                return true;
                            }
                            int i4 = k37Var.e;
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

    public final boolean b(defpackage.zye r7, defpackage.zye r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od3.b(zye, zye):boolean");
    }
}
