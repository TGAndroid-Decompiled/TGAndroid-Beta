package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class i08 extends ekb {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(l48 l48Var, byte[] bArr) {
        if (l48Var.a() < bArr.length) {
            return false;
        }
        int i = l48Var.b;
        byte[] bArr2 = new byte[bArr.length];
        l48Var.k(0, bArr.length, bArr2);
        l48Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override
    public final long b(l48 l48Var) {
        byte[] bArr = l48Var.a;
        byte b = 0;
        byte b2 = bArr[0];
        if (bArr.length > 1) {
            b = bArr[1];
        }
        return (this.i * q3f.b(b2, b)) / 1000000;
    }

    @Override
    public final boolean c(l48 l48Var, long j, dkb dkbVar) {
        if (e(l48Var, o)) {
            byte[] copyOf = Arrays.copyOf(l48Var.a, l48Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = q3f.a(copyOf);
            if (((mr4) dkbVar.b) == null) {
                lr4 lr4Var = new lr4();
                lr4Var.r = uk7.n("audio/ogg");
                lr4Var.s = uk7.n("audio/opus");
                lr4Var.M = i;
                lr4Var.O = 48000;
                lr4Var.v = a;
                dkbVar.b = new mr4(lr4Var);
                return true;
            }
        } else {
            boolean e = e(l48Var, p);
            mr4 mr4Var = (mr4) dkbVar.b;
            if (e) {
                mr4Var.getClass();
                if (!this.n) {
                    this.n = true;
                    l48Var.O(8);
                    lk7 a2 = fwc.a(rs5.r((String[]) hbf.b(l48Var, false, false).b));
                    if (a2 != null) {
                        lr4 a3 = ((mr4) dkbVar.b).a();
                        a3.l = a2.b(((mr4) dkbVar.b).m);
                        dkbVar.b = new mr4(a3);
                        return true;
                    }
                }
            } else {
                mr4Var.getClass();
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
