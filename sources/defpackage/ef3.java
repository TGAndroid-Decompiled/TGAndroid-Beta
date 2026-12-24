package defpackage;
public final class ef3 {
    public final String a;
    public int b;
    public long c;
    public final f77 d;
    public boolean e;
    public boolean f;
    public final ff3 g;

    public ef3(ff3 ff3Var, String str, int i, f77 f77Var) {
        long j;
        this.g = ff3Var;
        this.a = str;
        this.b = i;
        if (f77Var == null) {
            j = -1;
        } else {
            j = f77Var.d;
        }
        this.c = j;
        if (f77Var != null && f77Var.c()) {
            this.d = f77Var;
        }
    }

    public final boolean a(ok okVar) {
        f77 f77Var = okVar.d;
        y4c y4cVar = okVar.b;
        if (f77Var == null) {
            if (this.b != okVar.c) {
                return true;
            }
            return false;
        }
        long j = this.c;
        if (j != -1) {
            if (f77Var.d <= j) {
                f77 f77Var2 = this.d;
                if (f77Var2 != null) {
                    int i = f77Var2.b;
                    int b = y4cVar.b(f77Var.a);
                    int b2 = y4cVar.b(f77Var2.a);
                    if (f77Var.d >= f77Var2.d && b >= b2) {
                        if (b <= b2) {
                            if (f77Var.c()) {
                                int i2 = f77Var.b;
                                int i3 = f77Var.c;
                                if (i2 <= i) {
                                    if (i2 == i && i3 > f77Var2.c) {
                                        return true;
                                    }
                                    return false;
                                }
                                return true;
                            }
                            int i4 = f77Var.e;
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

    public final boolean b(defpackage.y4c r7, defpackage.y4c r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef3.b(y4c, y4c):boolean");
    }
}
