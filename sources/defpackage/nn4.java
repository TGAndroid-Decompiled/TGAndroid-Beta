package defpackage;

import java.util.Arrays;
public final class nn4 extends ilb {
    public on4 n;
    public c01 o;

    @Override
    public final boolean c(z58 z58Var, long j, dq4 dq4Var) {
        byte[] bArr = z58Var.a;
        on4 on4Var = this.n;
        if (on4Var == null) {
            on4 on4Var2 = new on4(17, bArr);
            this.n = on4Var2;
            tr4 a = on4Var2.c(Arrays.copyOfRange(bArr, 9, z58Var.c), null).a();
            a.r = gm7.n("audio/ogg");
            dq4Var.b = new ur4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) == 3) {
            i37 b2 = bve.b(z58Var);
            on4 on4Var3 = new on4(on4Var.a, on4Var.b, on4Var.c, on4Var.d, on4Var.e, on4Var.g, on4Var.h, on4Var.j, b2, on4Var.l);
            this.n = on4Var3;
            ?? obj = new Object();
            obj.c = on4Var3;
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
                dq4Var.c = c01Var;
            }
            ((ur4) dq4Var.b).getClass();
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
