package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class sa8 extends uwb {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(ye8 ye8Var, byte[] bArr) {
        if (ye8Var.a() < bArr.length) {
            return false;
        }
        int i = ye8Var.b;
        byte[] bArr2 = new byte[bArr.length];
        ye8Var.k(0, bArr.length, bArr2);
        ye8Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override
    public final long b(ye8 ye8Var) {
        byte[] bArr = ye8Var.a;
        byte b = 0;
        byte b2 = bArr[0];
        if (bArr.length > 1) {
            b = bArr[1];
        }
        return (this.i * yjf.b(b2, b)) / 1000000;
    }

    @Override
    public final boolean c(ye8 ye8Var, long j, s8b s8bVar) {
        if (e(ye8Var, o)) {
            byte[] copyOf = Arrays.copyOf(ye8Var.a, ye8Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = yjf.a(copyOf);
            if (((ix4) s8bVar.b) == null) {
                hx4 hx4Var = new hx4();
                hx4Var.r = zt7.n("audio/ogg");
                hx4Var.s = zt7.n("audio/opus");
                hx4Var.M = i;
                hx4Var.O = 48000;
                hx4Var.v = a;
                s8bVar.b = new ix4(hx4Var);
                return true;
            }
        } else {
            boolean e = e(ye8Var, p);
            ix4 ix4Var = (ix4) s8bVar.b;
            if (e) {
                ix4Var.getClass();
                if (!this.n) {
                    this.n = true;
                    ye8Var.O(8);
                    qt7 a2 = ybd.a(b16.r((String[]) prf.b(ye8Var, false, false).b));
                    if (a2 != null) {
                        hx4 a3 = ((ix4) s8bVar.b).a();
                        a3.l = a2.b(((ix4) s8bVar.b).m);
                        s8bVar.b = new ix4(a3);
                        return true;
                    }
                }
            } else {
                ix4Var.getClass();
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
