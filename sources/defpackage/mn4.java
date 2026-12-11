package defpackage;

import java.util.Arrays;
public final class mn4 extends dlb {
    public nn4 n;
    public c01 o;

    @Override
    public final boolean c(o58 o58Var, long j, bq4 bq4Var) {
        byte[] bArr = o58Var.a;
        nn4 nn4Var = this.n;
        if (nn4Var == null) {
            nn4 nn4Var2 = new nn4(17, bArr);
            this.n = nn4Var2;
            rr4 a = nn4Var2.c(Arrays.copyOfRange(bArr, 9, o58Var.c), null).a();
            a.r = tl7.n("audio/ogg");
            bq4Var.b = new sr4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) == 3) {
            w27 b2 = tue.b(o58Var);
            nn4 nn4Var3 = new nn4(nn4Var.a, nn4Var.b, nn4Var.c, nn4Var.d, nn4Var.e, nn4Var.g, nn4Var.h, nn4Var.j, b2, nn4Var.l);
            this.n = nn4Var3;
            ?? obj = new Object();
            obj.c = nn4Var3;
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
                bq4Var.c = c01Var;
            }
            ((sr4) bq4Var.b).getClass();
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
