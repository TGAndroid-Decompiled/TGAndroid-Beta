package defpackage;
public final class vc3 {
    public final String a;
    public int b;
    public long c;
    public final z07 d;
    public boolean e;
    public boolean f;
    public final wc3 g;

    public vc3(wc3 wc3Var, String str, int i, z07 z07Var) {
        long j;
        this.g = wc3Var;
        this.a = str;
        this.b = i;
        if (z07Var == null) {
            j = -1;
        } else {
            j = z07Var.d;
        }
        this.c = j;
        if (z07Var != null && z07Var.c()) {
            this.d = z07Var;
        }
    }

    public final boolean a(tj tjVar) {
        z07 z07Var = tjVar.d;
        qub qubVar = tjVar.b;
        if (z07Var == null) {
            if (this.b != tjVar.c) {
                return true;
            }
            return false;
        }
        long j = this.c;
        if (j != -1) {
            if (z07Var.d <= j) {
                z07 z07Var2 = this.d;
                if (z07Var2 != null) {
                    int i = z07Var2.b;
                    int b = qubVar.b(z07Var.a);
                    int b2 = qubVar.b(z07Var2.a);
                    if (z07Var.d >= z07Var2.d && b >= b2) {
                        if (b <= b2) {
                            if (z07Var.c()) {
                                int i2 = z07Var.b;
                                int i3 = z07Var.c;
                                if (i2 <= i) {
                                    if (i2 == i && i3 > z07Var2.c) {
                                        return true;
                                    }
                                    return false;
                                }
                                return true;
                            }
                            int i4 = z07Var.e;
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

    public final boolean b(defpackage.qub r7, defpackage.qub r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vc3.b(qub, qub):boolean");
    }
}
