package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class gy7 extends uhb {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(j28 j28Var, byte[] bArr) {
        if (j28Var.a() < bArr.length) {
            return false;
        }
        int i = j28Var.b;
        byte[] bArr2 = new byte[bArr.length];
        j28Var.k(0, bArr.length, bArr2);
        j28Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override
    public final long b(j28 j28Var) {
        byte[] bArr = j28Var.a;
        byte b = 0;
        byte b2 = bArr[0];
        if (bArr.length > 1) {
            b = bArr[1];
        }
        return (this.i * w0f.b(b2, b)) / 1000000;
    }

    @Override
    public final boolean c(j28 j28Var, long j, thb thbVar) {
        if (e(j28Var, o)) {
            byte[] copyOf = Arrays.copyOf(j28Var.a, j28Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = w0f.a(copyOf);
            if (((jq4) thbVar.b) == null) {
                iq4 iq4Var = new iq4();
                iq4Var.r = oj7.n("audio/ogg");
                iq4Var.s = oj7.n("audio/opus");
                iq4Var.M = i;
                iq4Var.O = 48000;
                iq4Var.v = a;
                thbVar.b = new jq4(iq4Var);
                return true;
            }
        } else {
            boolean e = e(j28Var, p);
            jq4 jq4Var = (jq4) thbVar.b;
            if (e) {
                jq4Var.getClass();
                if (!this.n) {
                    this.n = true;
                    j28Var.O(8);
                    fj7 a2 = qtc.a(or5.r((String[]) l8f.b(j28Var, false, false).b));
                    if (a2 != null) {
                        iq4 a3 = ((jq4) thbVar.b).a();
                        a3.l = a2.b(((jq4) thbVar.b).m);
                        thbVar.b = new jq4(a3);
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
