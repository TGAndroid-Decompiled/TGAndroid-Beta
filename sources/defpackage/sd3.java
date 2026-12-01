package defpackage;
public final class sd3 {
    public final String a;
    public int b;
    public long c;
    public final z27 d;
    public boolean e;
    public boolean f;
    public final td3 g;

    public sd3(td3 td3Var, String str, int i, z27 z27Var) {
        long j;
        this.g = td3Var;
        this.a = str;
        this.b = i;
        if (z27Var == null) {
            j = -1;
        } else {
            j = z27Var.d;
        }
        this.c = j;
        if (z27Var != null && z27Var.c()) {
            this.d = z27Var;
        }
    }

    public final boolean a(tj tjVar) {
        z27 z27Var = tjVar.d;
        cxb cxbVar = tjVar.b;
        if (z27Var == null) {
            if (this.b != tjVar.c) {
                return true;
            }
            return false;
        }
        long j = this.c;
        if (j != -1) {
            if (z27Var.d <= j) {
                z27 z27Var2 = this.d;
                if (z27Var2 != null) {
                    int i = z27Var2.b;
                    int b = cxbVar.b(z27Var.a);
                    int b2 = cxbVar.b(z27Var2.a);
                    if (z27Var.d >= z27Var2.d && b >= b2) {
                        if (b <= b2) {
                            if (z27Var.c()) {
                                int i2 = z27Var.b;
                                int i3 = z27Var.c;
                                if (i2 <= i) {
                                    if (i2 == i && i3 > z27Var2.c) {
                                        return true;
                                    }
                                    return false;
                                }
                                return true;
                            }
                            int i4 = z27Var.e;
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

    public final boolean b(defpackage.cxb r7, defpackage.cxb r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sd3.b(cxb, cxb):boolean");
    }
}
