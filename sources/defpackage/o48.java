package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class o48 extends umb {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(r88 r88Var, byte[] bArr) {
        if (r88Var.a() < bArr.length) {
            return false;
        }
        int i = r88Var.b;
        byte[] bArr2 = new byte[bArr.length];
        r88Var.k(0, bArr.length, bArr2);
        r88Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override
    public final long b(r88 r88Var) {
        byte[] bArr = r88Var.a;
        byte b = 0;
        byte b2 = bArr[0];
        if (bArr.length > 1) {
            b = bArr[1];
        }
        return (this.i * pxh.b(b2, b)) / 1000000;
    }

    @Override
    public final boolean c(r88 r88Var, long j, ul9 ul9Var) {
        if (e(r88Var, o)) {
            byte[] copyOf = Arrays.copyOf(r88Var.a, r88Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = pxh.a(copyOf);
            if (((et4) ul9Var.b) == null) {
                dt4 dt4Var = new dt4();
                dt4Var.r = xn7.n("audio/ogg");
                dt4Var.s = xn7.n("audio/opus");
                dt4Var.M = i;
                dt4Var.O = 48000;
                dt4Var.v = a;
                ul9Var.b = new et4(dt4Var);
                return true;
            }
        } else {
            boolean e = e(r88Var, p);
            et4 et4Var = (et4) ul9Var.b;
            if (e) {
                et4Var.getClass();
                if (!this.n) {
                    this.n = true;
                    r88Var.O(8);
                    on7 a2 = mpf.a(fv5.r(b6i.b(r88Var, false, false).a));
                    if (a2 != null) {
                        dt4 a3 = ((et4) ul9Var.b).a();
                        a3.l = a2.b(((et4) ul9Var.b).m);
                        ul9Var.b = new et4(a3);
                        return true;
                    }
                }
            } else {
                et4Var.getClass();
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
