package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class oa8 extends nwb {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(te8 te8Var, byte[] bArr) {
        if (te8Var.a() < bArr.length) {
            return false;
        }
        int i = te8Var.b;
        byte[] bArr2 = new byte[bArr.length];
        te8Var.k(0, bArr.length, bArr2);
        te8Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override
    public final long b(te8 te8Var) {
        byte[] bArr = te8Var.a;
        byte b = 0;
        byte b2 = bArr[0];
        if (bArr.length > 1) {
            b = bArr[1];
        }
        return (this.i * h3h.b(b2, b)) / 1000000;
    }

    @Override
    public final boolean c(te8 te8Var, long j, l8b l8bVar) {
        if (e(te8Var, o)) {
            byte[] copyOf = Arrays.copyOf(te8Var.a, te8Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = h3h.a(copyOf);
            if (((cx4) l8bVar.b) == null) {
                bx4 bx4Var = new bx4();
                bx4Var.r = vt7.n("audio/ogg");
                bx4Var.s = vt7.n("audio/opus");
                bx4Var.M = i;
                bx4Var.O = 48000;
                bx4Var.v = a;
                l8bVar.b = new cx4(bx4Var);
                return true;
            }
        } else {
            boolean e = e(te8Var, p);
            cx4 cx4Var = (cx4) l8bVar.b;
            if (e) {
                cx4Var.getClass();
                if (!this.n) {
                    this.n = true;
                    te8Var.O(8);
                    mt7 a2 = fve.a(t06.r((String[]) dbh.b(te8Var, false, false).b));
                    if (a2 != null) {
                        bx4 a3 = ((cx4) l8bVar.b).a();
                        a3.l = a2.b(((cx4) l8bVar.b).m);
                        l8bVar.b = new cx4(a3);
                        return true;
                    }
                }
            } else {
                cx4Var.getClass();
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
