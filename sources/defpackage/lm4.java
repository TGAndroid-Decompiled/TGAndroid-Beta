package defpackage;

import java.util.Arrays;
public final class lm4 extends lfb {
    public mm4 n;
    public yz0 o;

    @Override
    public final boolean c(h48 h48Var, long j, xc9 xc9Var) {
        byte[] bArr = h48Var.a;
        mm4 mm4Var = this.n;
        if (mm4Var == null) {
            mm4 mm4Var2 = new mm4(17, bArr);
            this.n = mm4Var2;
            pq4 a = mm4Var2.c(Arrays.copyOfRange(bArr, 9, h48Var.c), null).a();
            a.r = rj7.n("audio/ogg");
            xc9Var.b = new qq4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) == 3) {
            nw3 b2 = fxh.b(h48Var);
            mm4 mm4Var3 = new mm4(mm4Var.a, mm4Var.b, mm4Var.c, mm4Var.d, mm4Var.e, mm4Var.g, mm4Var.h, mm4Var.j, b2, mm4Var.l);
            this.n = mm4Var3;
            ?? obj = new Object();
            obj.c = mm4Var3;
            obj.d = b2;
            obj.a = -1L;
            obj.b = -1L;
            this.o = obj;
            return true;
        } else if (b != -1) {
            return true;
        } else {
            yz0 yz0Var = this.o;
            if (yz0Var != null) {
                yz0Var.a = j;
                xc9Var.c = yz0Var;
            }
            ((qq4) xc9Var.b).getClass();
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
