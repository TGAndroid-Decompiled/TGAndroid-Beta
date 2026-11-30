package defpackage;

import java.util.Arrays;
public final class bl4 extends lfb {
    public cl4 n;
    public uy0 o;

    @Override
    public final boolean c(b08 b08Var, long j, z9b z9bVar) {
        byte[] bArr = b08Var.a;
        cl4 cl4Var = this.n;
        if (cl4Var == null) {
            cl4 cl4Var2 = new cl4(17, bArr);
            this.n = cl4Var2;
            hp4 a = cl4Var2.c(Arrays.copyOfRange(bArr, 9, b08Var.c), null).a();
            a.r = lh7.n("audio/ogg");
            z9bVar.b = new ip4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) == 3) {
            th2 b2 = ioe.b(b08Var);
            cl4 cl4Var3 = new cl4(cl4Var.a, cl4Var.b, cl4Var.c, cl4Var.d, cl4Var.e, cl4Var.g, cl4Var.h, cl4Var.j, b2, cl4Var.l);
            this.n = cl4Var3;
            ?? obj = new Object();
            obj.c = cl4Var3;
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
                z9bVar.c = uy0Var;
            }
            ((ip4) z9bVar.b).getClass();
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
