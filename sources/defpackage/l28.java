package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class l28 extends pmb {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(p68 p68Var, byte[] bArr) {
        if (p68Var.a() < bArr.length) {
            return false;
        }
        int i = p68Var.b;
        byte[] bArr2 = new byte[bArr.length];
        p68Var.k(0, bArr.length, bArr2);
        p68Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override
    public final long b(p68 p68Var) {
        byte[] bArr = p68Var.a;
        byte b = 0;
        byte b2 = bArr[0];
        if (bArr.length > 1) {
            b = bArr[1];
        }
        return (this.i * d6f.b(b2, b)) / 1000000;
    }

    @Override
    public final boolean c(p68 p68Var, long j, oq4 oq4Var) {
        if (e(p68Var, o)) {
            byte[] copyOf = Arrays.copyOf(p68Var.a, p68Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = d6f.a(copyOf);
            if (((fs4) oq4Var.b) == null) {
                es4 es4Var = new es4();
                es4Var.r = qm7.n("audio/ogg");
                es4Var.s = qm7.n("audio/opus");
                es4Var.M = i;
                es4Var.O = 48000;
                es4Var.v = a;
                oq4Var.b = new fs4(es4Var);
                return true;
            }
        } else {
            boolean e = e(p68Var, p);
            fs4 fs4Var = (fs4) oq4Var.b;
            if (e) {
                fs4Var.getClass();
                if (!this.n) {
                    this.n = true;
                    p68Var.O(8);
                    hm7 a2 = qyc.a(wu5.r((String[]) tdf.b(p68Var, false, false).b));
                    if (a2 != null) {
                        es4 a3 = ((fs4) oq4Var.b).a();
                        a3.l = a2.b(((fs4) oq4Var.b).m);
                        oq4Var.b = new fs4(a3);
                        return true;
                    }
                }
            } else {
                fs4Var.getClass();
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
