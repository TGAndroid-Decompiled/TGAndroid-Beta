package defpackage;
public final class ud3 {
    public final String a;
    public int b;
    public long c;
    public final s17 d;
    public boolean e;
    public boolean f;
    public final vd3 g;

    public ud3(vd3 vd3Var, String str, int i, s17 s17Var) {
        long j;
        this.g = vd3Var;
        this.a = str;
        this.b = i;
        if (s17Var == null) {
            j = -1;
        } else {
            j = s17Var.d;
        }
        this.c = j;
        if (s17Var != null && s17Var.c()) {
            this.d = s17Var;
        }
    }

    public final boolean a(uk ukVar) {
        s17 s17Var = ukVar.d;
        cvb cvbVar = ukVar.b;
        if (s17Var == null) {
            if (this.b != ukVar.c) {
                return true;
            }
            return false;
        }
        long j = this.c;
        if (j != -1) {
            if (s17Var.d <= j) {
                s17 s17Var2 = this.d;
                if (s17Var2 != null) {
                    int i = s17Var2.b;
                    int b = cvbVar.b(s17Var.a);
                    int b2 = cvbVar.b(s17Var2.a);
                    if (s17Var.d >= s17Var2.d && b >= b2) {
                        if (b <= b2) {
                            if (s17Var.c()) {
                                int i2 = s17Var.b;
                                int i3 = s17Var.c;
                                if (i2 <= i) {
                                    if (i2 == i && i3 > s17Var2.c) {
                                        return true;
                                    }
                                    return false;
                                }
                                return true;
                            }
                            int i4 = s17Var.e;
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

    public final boolean b(defpackage.cvb r7, defpackage.cvb r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ud3.b(cvb, cvb):boolean");
    }
}
