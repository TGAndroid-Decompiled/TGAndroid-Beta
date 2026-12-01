package defpackage;
public final class sd3 {
    public final String a;
    public int b;
    public long c;
    public final y27 d;
    public boolean e;
    public boolean f;
    public final td3 g;

    public sd3(td3 td3Var, String str, int i, y27 y27Var) {
        long j;
        this.g = td3Var;
        this.a = str;
        this.b = i;
        if (y27Var == null) {
            j = -1;
        } else {
            j = y27Var.d;
        }
        this.c = j;
        if (y27Var != null && y27Var.c()) {
            this.d = y27Var;
        }
    }

    public final boolean a(tj tjVar) {
        y27 y27Var = tjVar.d;
        zwb zwbVar = tjVar.b;
        if (y27Var == null) {
            if (this.b != tjVar.c) {
                return true;
            }
            return false;
        }
        long j = this.c;
        if (j != -1) {
            if (y27Var.d <= j) {
                y27 y27Var2 = this.d;
                if (y27Var2 != null) {
                    int i = y27Var2.b;
                    int b = zwbVar.b(y27Var.a);
                    int b2 = zwbVar.b(y27Var2.a);
                    if (y27Var.d >= y27Var2.d && b >= b2) {
                        if (b <= b2) {
                            if (y27Var.c()) {
                                int i2 = y27Var.b;
                                int i3 = y27Var.c;
                                if (i2 <= i) {
                                    if (i2 == i && i3 > y27Var2.c) {
                                        return true;
                                    }
                                    return false;
                                }
                                return true;
                            }
                            int i4 = y27Var.e;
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

    public final boolean b(defpackage.zwb r7, defpackage.zwb r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sd3.b(zwb, zwb):boolean");
    }
}
