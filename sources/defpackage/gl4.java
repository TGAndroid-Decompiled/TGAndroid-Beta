package defpackage;

import java.util.Arrays;
public final class gl4 extends sgb {
    public hl4 n;
    public uy0 o;

    @Override
    public final boolean c(i18 i18Var, long j, gbb gbbVar) {
        byte[] bArr = i18Var.a;
        hl4 hl4Var = this.n;
        if (hl4Var == null) {
            hl4 hl4Var2 = new hl4(17, bArr);
            this.n = hl4Var2;
            mp4 a = hl4Var2.c(Arrays.copyOfRange(bArr, 9, i18Var.c), null).a();
            a.r = oi7.n("audio/ogg");
            gbbVar.b = new np4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) == 3) {
            uh2 b2 = iqe.b(i18Var);
            hl4 hl4Var3 = new hl4(hl4Var.a, hl4Var.b, hl4Var.c, hl4Var.d, hl4Var.e, hl4Var.g, hl4Var.h, hl4Var.j, b2, hl4Var.l);
            this.n = hl4Var3;
            ?? obj = new Object();
            obj.c = hl4Var3;
            obj.d = b2;
            obj.a = -1L;
            obj.b = -1L;
            this.o = obj;
            return true;
        } else if (b != -1) {
            return true;
        } else {
            uy0 uy0Var = this.o;
            if (uy0Var != null) {
                uy0Var.a = j;
                gbbVar.c = uy0Var;
            }
            ((np4) gbbVar.b).getClass();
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
