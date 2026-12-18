package defpackage;
public final class eh3 {
    public final String a;
    public int b;
    public long c;
    public final sb7 d;
    public boolean e;
    public boolean f;
    public final fh3 g;

    public eh3(fh3 fh3Var, String str, int i, sb7 sb7Var) {
        long j;
        this.g = fh3Var;
        this.a = str;
        this.b = i;
        if (sb7Var == null) {
            j = -1;
        } else {
            j = sb7Var.d;
        }
        this.c = j;
        if (sb7Var != null && sb7Var.c()) {
            this.d = sb7Var;
        }
    }

    public final boolean a(pk pkVar) {
        sb7 sb7Var = pkVar.d;
        uac uacVar = pkVar.b;
        if (sb7Var == null) {
            if (this.b != pkVar.c) {
                return true;
            }
            return false;
        }
        long j = this.c;
        if (j != -1) {
            if (sb7Var.d <= j) {
                sb7 sb7Var2 = this.d;
                if (sb7Var2 != null) {
                    int i = sb7Var2.b;
                    int b = uacVar.b(sb7Var.a);
                    int b2 = uacVar.b(sb7Var2.a);
                    if (sb7Var.d >= sb7Var2.d && b >= b2) {
                        if (b <= b2) {
                            if (sb7Var.c()) {
                                int i2 = sb7Var.b;
                                int i3 = sb7Var.c;
                                if (i2 <= i) {
                                    if (i2 == i && i3 > sb7Var2.c) {
                                        return true;
                                    }
                                    return false;
                                }
                                return true;
                            }
                            int i4 = sb7Var.e;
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

    public final boolean b(defpackage.uac r7, defpackage.uac r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eh3.b(uac, uac):boolean");
    }
}
