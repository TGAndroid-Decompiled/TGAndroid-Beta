package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class e08 extends lfb {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(h48 h48Var, byte[] bArr) {
        if (h48Var.a() < bArr.length) {
            return false;
        }
        int i = h48Var.b;
        byte[] bArr2 = new byte[bArr.length];
        h48Var.k(0, bArr.length, bArr2);
        h48Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override
    public final long b(h48 h48Var) {
        byte[] bArr = h48Var.a;
        byte b = 0;
        byte b2 = bArr[0];
        if (bArr.length > 1) {
            b = bArr[1];
        }
        return (this.i * x5i.b(b2, b)) / 1000000;
    }

    @Override
    public final boolean c(h48 h48Var, long j, xc9 xc9Var) {
        if (e(h48Var, o)) {
            byte[] copyOf = Arrays.copyOf(h48Var.a, h48Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = x5i.a(copyOf);
            if (((qq4) xc9Var.b) == null) {
                pq4 pq4Var = new pq4();
                pq4Var.r = rj7.n("audio/ogg");
                pq4Var.s = rj7.n("audio/opus");
                pq4Var.M = i;
                pq4Var.O = 48000;
                pq4Var.v = a;
                xc9Var.b = new qq4(pq4Var);
                return true;
            }
        } else {
            boolean e = e(h48Var, p);
            qq4 qq4Var = (qq4) xc9Var.b;
            if (e) {
                qq4Var.getClass();
                if (!this.n) {
                    this.n = true;
                    h48Var.O(8);
                    ij7 a2 = pxf.a(vr5.r(tei.b(h48Var, false, false).a));
                    if (a2 != null) {
                        pq4 a3 = ((qq4) xc9Var.b).a();
                        a3.l = a2.b(((qq4) xc9Var.b).m);
                        xc9Var.b = new qq4(a3);
                        return true;
                    }
                }
            } else {
                qq4Var.getClass();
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
