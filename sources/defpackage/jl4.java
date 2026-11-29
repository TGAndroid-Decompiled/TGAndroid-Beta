package defpackage;

import java.util.Arrays;
public final class jl4 extends vfb {
    public kl4 n;
    public tz0 o;

    @Override
    public final boolean c(n08 n08Var, long j, ufb ufbVar) {
        byte[] bArr = n08Var.a;
        kl4 kl4Var = this.n;
        if (kl4Var == null) {
            kl4 kl4Var2 = new kl4(17, bArr);
            this.n = kl4Var2;
            mp4 a = kl4Var2.c(Arrays.copyOfRange(bArr, 9, n08Var.c), null).a();
            a.r = hi7.n("audio/ogg");
            ufbVar.b = new np4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) == 3) {
            nz6 b2 = woe.b(n08Var);
            kl4 kl4Var3 = new kl4(kl4Var.a, kl4Var.b, kl4Var.c, kl4Var.d, kl4Var.e, kl4Var.g, kl4Var.h, kl4Var.j, b2, kl4Var.l);
            this.n = kl4Var3;
            ?? obj = new Object();
            obj.c = kl4Var3;
            obj.d = b2;
            obj.a = -1L;
            obj.b = -1L;
            this.o = obj;
            return true;
        } else if (b != -1) {
            return true;
        } else {
            tz0 tz0Var = this.o;
            if (tz0Var != null) {
                tz0Var.a = j;
                ufbVar.c = tz0Var;
            }
            ((np4) ufbVar.b).getClass();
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
