package defpackage;

import java.util.Arrays;
public final class bt4 extends uwb {
    public dt4 n;
    public q11 o;

    @Override
    public final boolean c(ye8 ye8Var, long j, s8b s8bVar) {
        byte[] bArr = ye8Var.a;
        dt4 dt4Var = this.n;
        if (dt4Var == null) {
            dt4 dt4Var2 = new dt4(17, bArr);
            this.n = dt4Var2;
            hx4 a = dt4Var2.c(Arrays.copyOfRange(bArr, 9, ye8Var.c), null).a();
            a.r = zt7.n("audio/ogg");
            s8bVar.b = new ix4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) == 3) {
            ct4 b2 = cbf.b(ye8Var);
            dt4 dt4Var3 = new dt4(dt4Var.a, dt4Var.b, dt4Var.c, dt4Var.d, dt4Var.e, dt4Var.g, dt4Var.h, dt4Var.j, b2, dt4Var.l);
            this.n = dt4Var3;
            ?? obj = new Object();
            obj.c = dt4Var3;
            obj.d = b2;
            obj.a = -1L;
            obj.b = -1L;
            this.o = obj;
            return true;
        } else if (b != -1) {
            return true;
        } else {
            q11 q11Var = this.o;
            if (q11Var != null) {
                q11Var.a = j;
                s8bVar.c = q11Var;
            }
            ((ix4) s8bVar.b).getClass();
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
