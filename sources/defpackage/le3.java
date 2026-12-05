package defpackage;
public final class le3 {
    public final String a;
    public int b;
    public long c;
    public final d47 d;
    public boolean e;
    public boolean f;
    public final me3 g;

    public le3(me3 me3Var, String str, int i, d47 d47Var) {
        long j;
        this.g = me3Var;
        this.a = str;
        this.b = i;
        if (d47Var == null) {
            j = -1;
        } else {
            j = d47Var.d;
        }
        this.c = j;
        if (d47Var != null && d47Var.c()) {
            this.d = d47Var;
        }
    }

    public final boolean a(ck ckVar) {
        d47 d47Var = ckVar.d;
        nzb nzbVar = ckVar.b;
        if (d47Var == null) {
            if (this.b != ckVar.c) {
                return true;
            }
            return false;
        }
        long j = this.c;
        if (j != -1) {
            if (d47Var.d <= j) {
                d47 d47Var2 = this.d;
                if (d47Var2 != null) {
                    int i = d47Var2.b;
                    int b = nzbVar.b(d47Var.a);
                    int b2 = nzbVar.b(d47Var2.a);
                    if (d47Var.d >= d47Var2.d && b >= b2) {
                        if (b <= b2) {
                            if (d47Var.c()) {
                                int i2 = d47Var.b;
                                int i3 = d47Var.c;
                                if (i2 <= i) {
                                    if (i2 == i && i3 > d47Var2.c) {
                                        return true;
                                    }
                                    return false;
                                }
                                return true;
                            }
                            int i4 = d47Var.e;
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

    public final boolean b(defpackage.nzb r7, defpackage.nzb r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.le3.b(nzb, nzb):boolean");
    }
}
