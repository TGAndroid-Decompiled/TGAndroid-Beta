package defpackage;

import java.io.EOFException;
public final class nu7 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    public final i18 g = new i18(255);

    public final boolean a(ob3 ob3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        i18 i18Var = this.g;
        i18Var.K(27);
        try {
            z2 = ob3Var.d(i18Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (z) {
                z2 = false;
            } else {
                throw e;
            }
        }
        if (z2 && i18Var.C() == 1332176723) {
            if (i18Var.A() != 0) {
                if (!z) {
                    throw l18.d("unsupported bit stream revision");
                }
            } else {
                this.a = i18Var.A();
                this.b = i18Var.p();
                i18Var.r();
                i18Var.r();
                i18Var.r();
                ?? A = i18Var.A();
                this.c = A;
                this.d = A + 27;
                i18Var.K(A);
                try {
                    z3 = ob3Var.d(i18Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (z) {
                        z3 = false;
                    } else {
                        throw e2;
                    }
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = i18Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(defpackage.ob3 r9, long r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nu7.b(ob3, long):boolean");
    }
}
