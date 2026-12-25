package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class v98 extends wvb {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(yd8 yd8Var, byte[] bArr) {
        if (yd8Var.a() < bArr.length) {
            return false;
        }
        int i = yd8Var.b;
        byte[] bArr2 = new byte[bArr.length];
        yd8Var.k(0, bArr.length, bArr2);
        yd8Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override
    public final long b(yd8 yd8Var) {
        byte[] bArr = yd8Var.a;
        byte b = 0;
        byte b2 = bArr[0];
        if (bArr.length > 1) {
            b = bArr[1];
        }
        return (this.i * sif.b(b2, b)) / 1000000;
    }

    @Override
    public final boolean c(yd8 yd8Var, long j, t7b t7bVar) {
        if (e(yd8Var, o)) {
            byte[] copyOf = Arrays.copyOf(yd8Var.a, yd8Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = sif.a(copyOf);
            if (((gx4) t7bVar.b) == null) {
                fx4 fx4Var = new fx4();
                fx4Var.r = lt7.n("audio/ogg");
                fx4Var.s = lt7.n("audio/opus");
                fx4Var.M = i;
                fx4Var.O = 48000;
                fx4Var.v = a;
                t7bVar.b = new gx4(fx4Var);
                return true;
            }
        } else {
            boolean e = e(yd8Var, p);
            gx4 gx4Var = (gx4) t7bVar.b;
            if (e) {
                gx4Var.getClass();
                if (!this.n) {
                    this.n = true;
                    yd8Var.O(8);
                    ct7 a2 = oad.a(x06.r((String[]) iqf.b(yd8Var, false, false).b));
                    if (a2 != null) {
                        fx4 a3 = ((gx4) t7bVar.b).a();
                        a3.l = a2.b(((gx4) t7bVar.b).m);
                        t7bVar.b = new gx4(a3);
                        return true;
                    }
                }
            } else {
                gx4Var.getClass();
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
