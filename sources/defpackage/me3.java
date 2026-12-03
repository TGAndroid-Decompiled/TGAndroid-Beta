package defpackage;
public final class me3 {
    public final String a;
    public int b;
    public long c;
    public final t37 d;
    public boolean e;
    public boolean f;
    public final ne3 g;

    public me3(ne3 ne3Var, String str, int i, t37 t37Var) {
        long j;
        this.g = ne3Var;
        this.a = str;
        this.b = i;
        if (t37Var == null) {
            j = -1;
        } else {
            j = t37Var.d;
        }
        this.c = j;
        if (t37Var != null && t37Var.c()) {
            this.d = t37Var;
        }
    }

    public final boolean a(ck ckVar) {
        t37 t37Var = ckVar.d;
        wxb wxbVar = ckVar.b;
        if (t37Var == null) {
            if (this.b != ckVar.c) {
                return true;
            }
            return false;
        }
        long j = this.c;
        if (j != -1) {
            if (t37Var.d <= j) {
                t37 t37Var2 = this.d;
                if (t37Var2 != null) {
                    int i = t37Var2.b;
                    int b = wxbVar.b(t37Var.a);
                    int b2 = wxbVar.b(t37Var2.a);
                    if (t37Var.d >= t37Var2.d && b >= b2) {
                        if (b <= b2) {
                            if (t37Var.c()) {
                                int i2 = t37Var.b;
                                int i3 = t37Var.c;
                                if (i2 <= i) {
                                    if (i2 == i && i3 > t37Var2.c) {
                                        return true;
                                    }
                                    return false;
                                }
                                return true;
                            }
                            int i4 = t37Var.e;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.me3.b(wxb, wxb):boolean");
    }
}
