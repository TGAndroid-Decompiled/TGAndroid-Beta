package defpackage;

import java.util.Arrays;
public final class ao4 extends pmb {
    public bo4 n;
    public c01 o;

    @Override
    public final boolean c(p68 p68Var, long j, oq4 oq4Var) {
        byte[] bArr = p68Var.a;
        bo4 bo4Var = this.n;
        if (bo4Var == null) {
            bo4 bo4Var2 = new bo4(17, bArr);
            this.n = bo4Var2;
            es4 a = bo4Var2.c(Arrays.copyOfRange(bArr, 9, p68Var.c), null).a();
            a.r = qm7.n("audio/ogg");
            oq4Var.b = new fs4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) == 3) {
            r37 b2 = qwe.b(p68Var);
            bo4 bo4Var3 = new bo4(bo4Var.a, bo4Var.b, bo4Var.c, bo4Var.d, bo4Var.e, bo4Var.g, bo4Var.h, bo4Var.j, b2, bo4Var.l);
            this.n = bo4Var3;
            ?? obj = new Object();
            obj.c = bo4Var3;
            obj.d = b2;
            obj.a = -1L;
            obj.b = -1L;
            this.o = obj;
            return true;
        } else if (b != -1) {
            return true;
        } else {
            c01 c01Var = this.o;
            if (c01Var != null) {
                c01Var.a = j;
                oq4Var.c = c01Var;
            }
            ((fs4) oq4Var.b).getClass();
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
