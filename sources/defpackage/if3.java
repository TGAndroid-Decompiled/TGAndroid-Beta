package defpackage;
public final class if3 {
    public final String a;
    public int b;
    public long c;
    public final w57 d;
    public boolean e;
    public boolean f;
    public final jf3 g;

    public if3(jf3 jf3Var, String str, int i, w57 w57Var) {
        long j;
        this.g = jf3Var;
        this.a = str;
        this.b = i;
        if (w57Var == null) {
            j = -1;
        } else {
            j = w57Var.d;
        }
        this.c = j;
        if (w57Var != null && w57Var.c()) {
            this.d = w57Var;
        }
    }

    public final boolean a(ok okVar) {
        w57 w57Var = okVar.d;
        a2c a2cVar = okVar.b;
        if (w57Var == null) {
            if (this.b != okVar.c) {
                return true;
            }
            return false;
        }
        long j = this.c;
        if (j != -1) {
            if (w57Var.d <= j) {
                w57 w57Var2 = this.d;
                if (w57Var2 != null) {
                    int i = w57Var2.b;
                    int b = a2cVar.b(w57Var.a);
                    int b2 = a2cVar.b(w57Var2.a);
                    if (w57Var.d >= w57Var2.d && b >= b2) {
                        if (b <= b2) {
                            if (w57Var.c()) {
                                int i2 = w57Var.b;
                                int i3 = w57Var.c;
                                if (i2 <= i) {
                                    if (i2 == i && i3 > w57Var2.c) {
                                        return true;
                                    }
                                    return false;
                                }
                                return true;
                            }
                            int i4 = w57Var.e;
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

    public final boolean b(defpackage.a2c r7, defpackage.a2c r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.if3.b(a2c, a2c):boolean");
    }
}
