package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class q28 extends zmb {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(t68 t68Var, byte[] bArr) {
        if (t68Var.a() < bArr.length) {
            return false;
        }
        int i = t68Var.b;
        byte[] bArr2 = new byte[bArr.length];
        t68Var.k(0, bArr.length, bArr2);
        t68Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override
    public final long b(t68 t68Var) {
        byte[] bArr = t68Var.a;
        byte b = 0;
        byte b2 = bArr[0];
        if (bArr.length > 1) {
            b = bArr[1];
        }
        return (this.i * p6f.b(b2, b)) / 1000000;
    }

    @Override
    public final boolean c(t68 t68Var, long j, rq4 rq4Var) {
        if (e(t68Var, o)) {
            byte[] copyOf = Arrays.copyOf(t68Var.a, t68Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = p6f.a(copyOf);
            if (((is4) rq4Var.b) == null) {
                hs4 hs4Var = new hs4();
                hs4Var.r = um7.n("audio/ogg");
                hs4Var.s = um7.n("audio/opus");
                hs4Var.M = i;
                hs4Var.O = 48000;
                hs4Var.v = a;
                rq4Var.b = new is4(hs4Var);
                return true;
            }
        } else {
            boolean e = e(t68Var, p);
            is4 is4Var = (is4) rq4Var.b;
            if (e) {
                is4Var.getClass();
                if (!this.n) {
                    this.n = true;
                    t68Var.O(8);
                    lm7 a2 = bzc.a(zu5.r((String[]) fef.b(t68Var, false, false).b));
                    if (a2 != null) {
                        hs4 a3 = ((is4) rq4Var.b).a();
                        a3.l = a2.b(((is4) rq4Var.b).m);
                        rq4Var.b = new is4(a3);
                        return true;
                    }
                }
            } else {
                is4Var.getClass();
                return false;
            }
        }
        return true;
    }

    @Override
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = false;
        }
    }
}
