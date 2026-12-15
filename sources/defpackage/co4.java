package defpackage;

import java.util.Arrays;
public final class co4 extends wmb {
    public do4 n;
    public c01 o;

    @Override
    public final boolean c(s68 s68Var, long j, qq4 qq4Var) {
        byte[] bArr = s68Var.a;
        do4 do4Var = this.n;
        if (do4Var == null) {
            do4 do4Var2 = new do4(17, bArr);
            this.n = do4Var2;
            gs4 a = do4Var2.c(Arrays.copyOfRange(bArr, 9, s68Var.c), null).a();
            a.r = tm7.n("audio/ogg");
            qq4Var.b = new hs4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) == 3) {
            u37 b2 = axe.b(s68Var);
            do4 do4Var3 = new do4(do4Var.a, do4Var.b, do4Var.c, do4Var.d, do4Var.e, do4Var.g, do4Var.h, do4Var.j, b2, do4Var.l);
            this.n = do4Var3;
            ?? obj = new Object();
            obj.c = do4Var3;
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
                qq4Var.c = c01Var;
            }
            ((hs4) qq4Var.b).getClass();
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
