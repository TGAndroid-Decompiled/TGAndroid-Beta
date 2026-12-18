package defpackage;

import java.util.Arrays;
public final class vr4 extends tub {
    public wr4 n;
    public q01 o;

    @Override
    public final boolean c(jd8 jd8Var, long j, iga igaVar) {
        byte[] bArr = jd8Var.a;
        wr4 wr4Var = this.n;
        if (wr4Var == null) {
            wr4 wr4Var2 = new wr4(17, bArr);
            this.n = wr4Var2;
            dw4 a = wr4Var2.c(Arrays.copyOfRange(bArr, 9, jd8Var.c), null).a();
            a.r = ns7.n("audio/ogg");
            igaVar.b = new ew4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) == 3) {
            o97 b2 = p8f.b(jd8Var);
            wr4 wr4Var3 = new wr4(wr4Var.a, wr4Var.b, wr4Var.c, wr4Var.d, wr4Var.e, wr4Var.g, wr4Var.h, wr4Var.j, b2, wr4Var.l);
            this.n = wr4Var3;
            ?? obj = new Object();
            obj.c = wr4Var3;
            obj.d = b2;
            obj.a = -1L;
            obj.b = -1L;
            this.o = obj;
            return true;
        } else if (b != -1) {
            return true;
        } else {
            q01 q01Var = this.o;
            if (q01Var != null) {
                q01Var.a = j;
                igaVar.c = q01Var;
            }
            ((ew4) igaVar.b).getClass();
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
