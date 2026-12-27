package defpackage;

import java.util.Arrays;
public final class ts4 extends nwb {
    public vs4 n;
    public k11 o;

    @Override
    public final boolean c(te8 te8Var, long j, l8b l8bVar) {
        byte[] bArr = te8Var.a;
        vs4 vs4Var = this.n;
        if (vs4Var == null) {
            vs4 vs4Var2 = new vs4(17, bArr);
            this.n = vs4Var2;
            bx4 a = vs4Var2.c(Arrays.copyOfRange(bArr, 9, te8Var.c), null).a();
            a.r = vt7.n("audio/ogg");
            l8bVar.b = new cx4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) == 3) {
            us4 b2 = jug.b(te8Var);
            vs4 vs4Var3 = new vs4(vs4Var.a, vs4Var.b, vs4Var.c, vs4Var.d, vs4Var.e, vs4Var.g, vs4Var.h, vs4Var.j, b2, vs4Var.l);
            this.n = vs4Var3;
            ?? obj = new Object();
            obj.c = vs4Var3;
            obj.d = b2;
            obj.a = -1L;
            obj.b = -1L;
            this.o = obj;
            return true;
        } else if (b != -1) {
            return true;
        } else {
            k11 k11Var = this.o;
            if (k11Var != null) {
                k11Var.a = j;
                l8bVar.c = k11Var;
            }
            ((cx4) l8bVar.b).getClass();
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
