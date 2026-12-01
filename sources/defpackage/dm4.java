package defpackage;

import java.util.Arrays;
public final class dm4 extends yhb {
    public em4 n;
    public fz0 o;

    @Override
    public final boolean c(n28 n28Var, long j, xhb xhbVar) {
        byte[] bArr = n28Var.a;
        em4 em4Var = this.n;
        if (em4Var == null) {
            em4 em4Var2 = new em4(17, bArr);
            this.n = em4Var2;
            iq4 a = em4Var2.c(Arrays.copyOfRange(bArr, 9, n28Var.c), null).a();
            a.r = pj7.n("audio/ogg");
            xhbVar.b = new jq4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) == 3) {
            t07 b2 = pre.b(n28Var);
            em4 em4Var3 = new em4(em4Var.a, em4Var.b, em4Var.c, em4Var.d, em4Var.e, em4Var.g, em4Var.h, em4Var.j, b2, em4Var.l);
            this.n = em4Var3;
            ?? obj = new Object();
            obj.c = em4Var3;
            obj.d = b2;
            obj.a = -1L;
            obj.b = -1L;
            this.o = obj;
            return true;
        } else if (b != -1) {
            return true;
        } else {
            fz0 fz0Var = this.o;
            if (fz0Var != null) {
                fz0Var.a = j;
                xhbVar.c = fz0Var;
            }
            ((jq4) xhbVar.b).getClass();
            return false;
        }
    }

    @Override
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
