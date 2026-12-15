package defpackage;

import java.util.Arrays;
public final class do4 extends bnb {
    public eo4 n;
    public c01 o;

    @Override
    public final boolean c(v68 v68Var, long j, rq4 rq4Var) {
        byte[] bArr = v68Var.a;
        eo4 eo4Var = this.n;
        if (eo4Var == null) {
            eo4 eo4Var2 = new eo4(17, bArr);
            this.n = eo4Var2;
            hs4 a = eo4Var2.c(Arrays.copyOfRange(bArr, 9, v68Var.c), null).a();
            a.r = wm7.n("audio/ogg");
            rq4Var.b = new is4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) == 3) {
            x37 b2 = exe.b(v68Var);
            eo4 eo4Var3 = new eo4(eo4Var.a, eo4Var.b, eo4Var.c, eo4Var.d, eo4Var.e, eo4Var.g, eo4Var.h, eo4Var.j, b2, eo4Var.l);
            this.n = eo4Var3;
            ?? obj = new Object();
            obj.c = eo4Var3;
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
                rq4Var.c = c01Var;
            }
            ((is4) rq4Var.b).getClass();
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
