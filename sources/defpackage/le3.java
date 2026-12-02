package defpackage;
public final class le3 {
    public final String a;
    public int b;
    public long c;
    public final s37 d;
    public boolean e;
    public boolean f;
    public final me3 g;

    public le3(me3 me3Var, String str, int i, s37 s37Var) {
        long j;
        this.g = me3Var;
        this.a = str;
        this.b = i;
        if (s37Var == null) {
            j = -1;
        } else {
            j = s37Var.d;
        }
        this.c = j;
        if (s37Var != null && s37Var.c()) {
            this.d = s37Var;
        }
    }

    public final boolean a(bk bkVar) {
        s37 s37Var = bkVar.d;
        xxb xxbVar = bkVar.b;
        if (s37Var == null) {
            if (this.b != bkVar.c) {
                return true;
            }
            return false;
        }
        long j = this.c;
        if (j != -1) {
            if (s37Var.d <= j) {
                s37 s37Var2 = this.d;
                if (s37Var2 != null) {
                    int i = s37Var2.b;
                    int b = xxbVar.b(s37Var.a);
                    int b2 = xxbVar.b(s37Var2.a);
                    if (s37Var.d >= s37Var2.d && b >= b2) {
                        if (b <= b2) {
                            if (s37Var.c()) {
                                int i2 = s37Var.b;
                                int i3 = s37Var.c;
                                if (i2 <= i) {
                                    if (i2 == i && i3 > s37Var2.c) {
                                        return true;
                                    }
                                    return false;
                                }
                                return true;
                            }
                            int i4 = s37Var.e;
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

    public final boolean b(defpackage.xxb r7, defpackage.xxb r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.le3.b(xxb, xxb):boolean");
    }
}
