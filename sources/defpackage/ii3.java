package defpackage;
public final class ii3 {
    public final String a;
    public int b;
    public long c;
    public final fd7 d;
    public boolean e;
    public boolean f;
    public final ji3 g;

    public ii3(ji3 ji3Var, String str, int i, fd7 fd7Var) {
        long j;
        this.g = ji3Var;
        this.a = str;
        this.b = i;
        if (fd7Var == null) {
            j = -1;
        } else {
            j = fd7Var.d;
        }
        this.c = j;
        if (fd7Var != null && fd7Var.c()) {
            this.d = fd7Var;
        }
    }

    public final boolean a(pl plVar) {
        fd7 fd7Var = plVar.d;
        wcc wccVar = plVar.b;
        if (fd7Var == null) {
            if (this.b != plVar.c) {
                return true;
            }
            return false;
        }
        long j = this.c;
        if (j != -1) {
            if (fd7Var.d <= j) {
                fd7 fd7Var2 = this.d;
                if (fd7Var2 != null) {
                    int i = fd7Var2.b;
                    int b = wccVar.b(fd7Var.a);
                    int b2 = wccVar.b(fd7Var2.a);
                    if (fd7Var.d >= fd7Var2.d && b >= b2) {
                        if (b <= b2) {
                            if (fd7Var.c()) {
                                int i2 = fd7Var.b;
                                int i3 = fd7Var.c;
                                if (i2 <= i) {
                                    if (i2 == i && i3 > fd7Var2.c) {
                                        return true;
                                    }
                                    return false;
                                }
                                return true;
                            }
                            int i4 = fd7Var.e;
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

    public final boolean b(defpackage.wcc r7, defpackage.wcc r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ii3.b(wcc, wcc):boolean");
    }
}
