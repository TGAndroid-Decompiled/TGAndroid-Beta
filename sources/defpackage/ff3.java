package defpackage;
public final class ff3 {
    public final String a;
    public int b;
    public long c;
    public final a67 d;
    public boolean e;
    public boolean f;
    public final gf3 g;

    public ff3(gf3 gf3Var, String str, int i, a67 a67Var) {
        long j;
        this.g = gf3Var;
        this.a = str;
        this.b = i;
        if (a67Var == null) {
            j = -1;
        } else {
            j = a67Var.d;
        }
        this.c = j;
        if (a67Var != null && a67Var.c()) {
            this.d = a67Var;
        }
    }

    public final boolean a(al alVar) {
        a67 a67Var = alVar.d;
        cne cneVar = alVar.b;
        if (a67Var == null) {
            if (this.b != alVar.c) {
                return true;
            }
            return false;
        }
        long j = this.c;
        if (j != -1) {
            if (a67Var.d <= j) {
                a67 a67Var2 = this.d;
                if (a67Var2 != null) {
                    int i = a67Var2.b;
                    int b = cneVar.b(a67Var.a);
                    int b2 = cneVar.b(a67Var2.a);
                    if (a67Var.d >= a67Var2.d && b >= b2) {
                        if (b <= b2) {
                            if (a67Var.c()) {
                                int i2 = a67Var.b;
                                int i3 = a67Var.c;
                                if (i2 <= i) {
                                    if (i2 == i && i3 > a67Var2.c) {
                                        return true;
                                    }
                                    return false;
                                }
                                return true;
                            }
                            int i4 = a67Var.e;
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

    public final boolean b(defpackage.cne r7, defpackage.cne r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff3.b(cne, cne):boolean");
    }
}
