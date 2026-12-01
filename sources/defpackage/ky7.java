package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class ky7 extends yhb {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(n28 n28Var, byte[] bArr) {
        if (n28Var.a() < bArr.length) {
            return false;
        }
        int i = n28Var.b;
        byte[] bArr2 = new byte[bArr.length];
        n28Var.k(0, bArr.length, bArr2);
        n28Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override
    public final long b(n28 n28Var) {
        byte[] bArr = n28Var.a;
        byte b = 0;
        byte b2 = bArr[0];
        if (bArr.length > 1) {
            b = bArr[1];
        }
        return (this.i * a1f.b(b2, b)) / 1000000;
    }

    @Override
    public final boolean c(n28 n28Var, long j, xhb xhbVar) {
        if (e(n28Var, o)) {
            byte[] copyOf = Arrays.copyOf(n28Var.a, n28Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = a1f.a(copyOf);
            if (((jq4) xhbVar.b) == null) {
                iq4 iq4Var = new iq4();
                iq4Var.r = pj7.n("audio/ogg");
                iq4Var.s = pj7.n("audio/opus");
                iq4Var.M = i;
                iq4Var.O = 48000;
                iq4Var.v = a;
                xhbVar.b = new jq4(iq4Var);
                return true;
            }
        } else {
            boolean e = e(n28Var, p);
            jq4 jq4Var = (jq4) xhbVar.b;
            if (e) {
                jq4Var.getClass();
                if (!this.n) {
                    this.n = true;
                    n28Var.O(8);
                    gj7 a2 = vtc.a(or5.r((String[]) p8f.b(n28Var, false, false).b));
                    if (a2 != null) {
                        iq4 a3 = ((jq4) xhbVar.b).a();
                        a3.l = a2.b(((jq4) xhbVar.b).m);
                        xhbVar.b = new jq4(a3);
                        return true;
                    }
                }
            } else {
                jq4Var.getClass();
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
