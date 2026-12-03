package defpackage;
public final class le3 {
    public final String a;
    public int b;
    public long c;
    public final r37 d;
    public boolean e;
    public boolean f;
    public final me3 g;

    public le3(me3 me3Var, String str, int i, r37 r37Var) {
        long j;
        this.g = me3Var;
        this.a = str;
        this.b = i;
        if (r37Var == null) {
            j = -1;
        } else {
            j = r37Var.d;
        }
        this.c = j;
        if (r37Var != null && r37Var.c()) {
            this.d = r37Var;
        }
    }

    public final boolean a(bk bkVar) {
        r37 r37Var = bkVar.d;
        wxb wxbVar = bkVar.b;
        if (r37Var == null) {
            if (this.b != bkVar.c) {
                return true;
            }
            return false;
        }
        long j = this.c;
        if (j != -1) {
            if (r37Var.d <= j) {
                r37 r37Var2 = this.d;
                if (r37Var2 != null) {
                    int i = r37Var2.b;
                    int b = wxbVar.b(r37Var.a);
                    int b2 = wxbVar.b(r37Var2.a);
                    if (r37Var.d >= r37Var2.d && b >= b2) {
                        if (b <= b2) {
                            if (r37Var.c()) {
                                int i2 = r37Var.b;
                                int i3 = r37Var.c;
                                if (i2 <= i) {
                                    if (i2 == i && i3 > r37Var2.c) {
                                        return true;
                                    }
                                    return false;
                                }
                                return true;
                            }
                            int i4 = r37Var.e;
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

    public final boolean b(defpackage.wxb r7, defpackage.wxb r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.le3.b(wxb, wxb):boolean");
    }
}
