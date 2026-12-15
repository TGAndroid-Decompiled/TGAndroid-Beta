package defpackage;
public final class if3 {
    public final String a;
    public int b;
    public long c;
    public final c67 d;
    public boolean e;
    public boolean f;
    public final jf3 g;

    public if3(jf3 jf3Var, String str, int i, c67 c67Var) {
        long j;
        this.g = jf3Var;
        this.a = str;
        this.b = i;
        if (c67Var == null) {
            j = -1;
        } else {
            j = c67Var.d;
        }
        this.c = j;
        if (c67Var != null && c67Var.c()) {
            this.d = c67Var;
        }
    }

    public final boolean a(ok okVar) {
        c67 c67Var = okVar.d;
        l2c l2cVar = okVar.b;
        if (c67Var == null) {
            if (this.b != okVar.c) {
                return true;
            }
            return false;
        }
        long j = this.c;
        if (j != -1) {
            if (c67Var.d <= j) {
                c67 c67Var2 = this.d;
                if (c67Var2 != null) {
                    int i = c67Var2.b;
                    int b = l2cVar.b(c67Var.a);
                    int b2 = l2cVar.b(c67Var2.a);
                    if (c67Var.d >= c67Var2.d && b >= b2) {
                        if (b <= b2) {
                            if (c67Var.c()) {
                                int i2 = c67Var.b;
                                int i3 = c67Var.c;
                                if (i2 <= i) {
                                    if (i2 == i && i3 > c67Var2.c) {
                                        return true;
                                    }
                                    return false;
                                }
                                return true;
                            }
                            int i4 = c67Var.e;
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

    public final boolean b(defpackage.l2c r7, defpackage.l2c r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.if3.b(l2c, l2c):boolean");
    }
}
