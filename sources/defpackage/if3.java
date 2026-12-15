package defpackage;
public final class if3 {
    public final String a;
    public int b;
    public long c;
    public final z57 d;
    public boolean e;
    public boolean f;
    public final jf3 g;

    public if3(jf3 jf3Var, String str, int i, z57 z57Var) {
        long j;
        this.g = jf3Var;
        this.a = str;
        this.b = i;
        if (z57Var == null) {
            j = -1;
        } else {
            j = z57Var.d;
        }
        this.c = j;
        if (z57Var != null && z57Var.c()) {
            this.d = z57Var;
        }
    }

    public final boolean a(ok okVar) {
        z57 z57Var = okVar.d;
        h2c h2cVar = okVar.b;
        if (z57Var == null) {
            if (this.b != okVar.c) {
                return true;
            }
            return false;
        }
        long j = this.c;
        if (j != -1) {
            if (z57Var.d <= j) {
                z57 z57Var2 = this.d;
                if (z57Var2 != null) {
                    int i = z57Var2.b;
                    int b = h2cVar.b(z57Var.a);
                    int b2 = h2cVar.b(z57Var2.a);
                    if (z57Var.d >= z57Var2.d && b >= b2) {
                        if (b <= b2) {
                            if (z57Var.c()) {
                                int i2 = z57Var.b;
                                int i3 = z57Var.c;
                                if (i2 <= i) {
                                    if (i2 == i && i3 > z57Var2.c) {
                                        return true;
                                    }
                                    return false;
                                }
                                return true;
                            }
                            int i4 = z57Var.e;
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

    public final boolean b(defpackage.h2c r7, defpackage.h2c r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.if3.b(h2c, h2c):boolean");
    }
}
