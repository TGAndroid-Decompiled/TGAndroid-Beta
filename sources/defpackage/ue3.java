package defpackage;
public final class ue3 {
    public final String a;
    public int b;
    public long c;
    public final b57 d;
    public boolean e;
    public boolean f;
    public final ve3 g;

    public ue3(ve3 ve3Var, String str, int i, b57 b57Var) {
        long j;
        this.g = ve3Var;
        this.a = str;
        this.b = i;
        if (b57Var == null) {
            j = -1;
        } else {
            j = b57Var.d;
        }
        this.c = j;
        if (b57Var != null && b57Var.c()) {
            this.d = b57Var;
        }
    }

    public final boolean a(nk nkVar) {
        b57 b57Var = nkVar.d;
        j0c j0cVar = nkVar.b;
        if (b57Var == null) {
            if (this.b != nkVar.c) {
                return true;
            }
            return false;
        }
        long j = this.c;
        if (j != -1) {
            if (b57Var.d <= j) {
                b57 b57Var2 = this.d;
                if (b57Var2 != null) {
                    int i = b57Var2.b;
                    int b = j0cVar.b(b57Var.a);
                    int b2 = j0cVar.b(b57Var2.a);
                    if (b57Var.d >= b57Var2.d && b >= b2) {
                        if (b <= b2) {
                            if (b57Var.c()) {
                                int i2 = b57Var.b;
                                int i3 = b57Var.c;
                                if (i2 <= i) {
                                    if (i2 == i && i3 > b57Var2.c) {
                                        return true;
                                    }
                                    return false;
                                }
                                return true;
                            }
                            int i4 = b57Var.e;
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

    public final boolean b(defpackage.j0c r7, defpackage.j0c r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ue3.b(j0c, j0c):boolean");
    }
}
