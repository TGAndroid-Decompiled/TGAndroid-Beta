package defpackage;

import java.util.Arrays;
public final class jn4 extends mkb {
    public kn4 n;
    public xz0 o;

    @Override
    public final boolean c(r48 r48Var, long j, xp4 xp4Var) {
        byte[] bArr = r48Var.a;
        kn4 kn4Var = this.n;
        if (kn4Var == null) {
            kn4 kn4Var2 = new kn4(17, bArr);
            this.n = kn4Var2;
            nr4 a = kn4Var2.c(Arrays.copyOfRange(bArr, 9, r48Var.c), null).a();
            a.r = al7.n("audio/ogg");
            xp4Var.b = new or4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) == 3) {
            e27 b2 = iue.b(r48Var);
            kn4 kn4Var3 = new kn4(kn4Var.a, kn4Var.b, kn4Var.c, kn4Var.d, kn4Var.e, kn4Var.g, kn4Var.h, kn4Var.j, b2, kn4Var.l);
            this.n = kn4Var3;
            ?? obj = new Object();
            obj.c = kn4Var3;
            obj.d = b2;
            obj.a = -1L;
            obj.b = -1L;
            this.o = obj;
            return true;
        } else if (b != -1) {
            return true;
        } else {
            xz0 xz0Var = this.o;
            if (xz0Var != null) {
                xz0Var.a = j;
                xp4Var.c = xz0Var;
            }
            ((or4) xp4Var.b).getClass();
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
