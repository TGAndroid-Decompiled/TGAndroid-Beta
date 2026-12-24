package defpackage;

import java.util.Arrays;
public final class ao4 extends apb {
    public bo4 n;
    public yz0 o;

    @Override
    public final boolean c(m88 m88Var, long j, zob zobVar) {
        byte[] bArr = m88Var.a;
        bo4 bo4Var = this.n;
        if (bo4Var == null) {
            bo4 bo4Var2 = new bo4(17, bArr);
            this.n = bo4Var2;
            hs4 a = bo4Var2.c(Arrays.copyOfRange(bArr, 9, m88Var.c), null).a();
            a.r = yn7.n("audio/ogg");
            zobVar.b = new is4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) == 3) {
            a57 b2 = e0f.b(m88Var);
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
            yz0 yz0Var = this.o;
            if (yz0Var != null) {
                yz0Var.a = j;
                zobVar.c = yz0Var;
            }
            ((is4) zobVar.b).getClass();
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
