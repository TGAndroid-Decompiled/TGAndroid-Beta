package defpackage;
public final class gf3 {
    public final String a;
    public int b;
    public long c;
    public final h77 d;
    public boolean e;
    public boolean f;
    public final hf3 g;

    public gf3(hf3 hf3Var, String str, int i, h77 h77Var) {
        long j;
        this.g = hf3Var;
        this.a = str;
        this.b = i;
        if (h77Var == null) {
            j = -1;
        } else {
            j = h77Var.d;
        }
        this.c = j;
        if (h77Var != null && h77Var.c()) {
            this.d = h77Var;
        }
    }

    public final boolean a(al alVar) {
        h77 h77Var = alVar.d;
        dqe dqeVar = alVar.b;
        if (h77Var == null) {
            if (this.b != alVar.c) {
                return true;
            }
            return false;
        }
        long j = this.c;
        if (j != -1) {
            if (h77Var.d <= j) {
                h77 h77Var2 = this.d;
                if (h77Var2 != null) {
                    int i = h77Var2.b;
                    int b = dqeVar.b(h77Var.a);
                    int b2 = dqeVar.b(h77Var2.a);
                    if (h77Var.d >= h77Var2.d && b >= b2) {
                        if (b <= b2) {
                            if (h77Var.c()) {
                                int i2 = h77Var.b;
                                int i3 = h77Var.c;
                                if (i2 <= i) {
                                    if (i2 == i && i3 > h77Var2.c) {
                                        return true;
                                    }
                                    return false;
                                }
                                return true;
                            }
                            int i4 = h77Var.e;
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

    public final boolean b(defpackage.dqe r7, defpackage.dqe r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf3.b(dqe, dqe):boolean");
    }
}
