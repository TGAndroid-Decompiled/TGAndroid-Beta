package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class p08 extends mkb {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(r48 r48Var, byte[] bArr) {
        if (r48Var.a() < bArr.length) {
            return false;
        }
        int i = r48Var.b;
        byte[] bArr2 = new byte[bArr.length];
        r48Var.k(0, bArr.length, bArr2);
        r48Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override
    public final long b(r48 r48Var) {
        byte[] bArr = r48Var.a;
        byte b = 0;
        byte b2 = bArr[0];
        if (bArr.length > 1) {
            b = bArr[1];
        }
        return (this.i * u3f.b(b2, b)) / 1000000;
    }

    @Override
    public final boolean c(r48 r48Var, long j, xp4 xp4Var) {
        if (e(r48Var, o)) {
            byte[] copyOf = Arrays.copyOf(r48Var.a, r48Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = u3f.a(copyOf);
            if (((or4) xp4Var.b) == null) {
                nr4 nr4Var = new nr4();
                nr4Var.r = al7.n("audio/ogg");
                nr4Var.s = al7.n("audio/opus");
                nr4Var.M = i;
                nr4Var.O = 48000;
                nr4Var.v = a;
                xp4Var.b = new or4(nr4Var);
                return true;
            }
        } else {
            boolean e = e(r48Var, p);
            or4 or4Var = (or4) xp4Var.b;
            if (e) {
                or4Var.getClass();
                if (!this.n) {
                    this.n = true;
                    r48Var.O(8);
                    rk7 a2 = mwc.a(ys5.r((String[]) nbf.b(r48Var, false, false).b));
                    if (a2 != null) {
                        nr4 a3 = ((or4) xp4Var.b).a();
                        a3.l = a2.b(((or4) xp4Var.b).m);
                        xp4Var.b = new or4(a3);
                        return true;
                    }
                }
            } else {
                or4Var.getClass();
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
