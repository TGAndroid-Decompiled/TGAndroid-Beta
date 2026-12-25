package defpackage;
public final class gi3 {
    public final String a;
    public int b;
    public long c;
    public final qc7 d;
    public boolean e;
    public boolean f;
    public final hi3 g;

    public gi3(hi3 hi3Var, String str, int i, qc7 qc7Var) {
        long j;
        this.g = hi3Var;
        this.a = str;
        this.b = i;
        if (qc7Var == null) {
            j = -1;
        } else {
            j = qc7Var.d;
        }
        this.c = j;
        if (qc7Var != null && qc7Var.c()) {
            this.d = qc7Var;
        }
    }

    public final boolean a(pl plVar) {
        qc7 qc7Var = plVar.d;
        lbc lbcVar = plVar.b;
        if (qc7Var == null) {
            if (this.b != plVar.c) {
                return true;
            }
            return false;
        }
        long j = this.c;
        if (j != -1) {
            if (qc7Var.d <= j) {
                qc7 qc7Var2 = this.d;
                if (qc7Var2 != null) {
                    int i = qc7Var2.b;
                    int b = lbcVar.b(qc7Var.a);
                    int b2 = lbcVar.b(qc7Var2.a);
                    if (qc7Var.d >= qc7Var2.d && b >= b2) {
                        if (b <= b2) {
                            if (qc7Var.c()) {
                                int i2 = qc7Var.b;
                                int i3 = qc7Var.c;
                                if (i2 <= i) {
                                    if (i2 == i && i3 > qc7Var2.c) {
                                        return true;
                                    }
                                    return false;
                                }
                                return true;
                            }
                            int i4 = qc7Var.e;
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

    public final boolean b(defpackage.lbc r7, defpackage.lbc r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gi3.b(lbc, lbc):boolean");
    }
}
