package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class p28 extends wmb {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(s68 s68Var, byte[] bArr) {
        if (s68Var.a() < bArr.length) {
            return false;
        }
        int i = s68Var.b;
        byte[] bArr2 = new byte[bArr.length];
        s68Var.k(0, bArr.length, bArr2);
        s68Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override
    public final long b(s68 s68Var) {
        byte[] bArr = s68Var.a;
        byte b = 0;
        byte b2 = bArr[0];
        if (bArr.length > 1) {
            b = bArr[1];
        }
        return (this.i * n6f.b(b2, b)) / 1000000;
    }

    @Override
    public final boolean c(s68 s68Var, long j, qq4 qq4Var) {
        if (e(s68Var, o)) {
            byte[] copyOf = Arrays.copyOf(s68Var.a, s68Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = n6f.a(copyOf);
            if (((hs4) qq4Var.b) == null) {
                gs4 gs4Var = new gs4();
                gs4Var.r = tm7.n("audio/ogg");
                gs4Var.s = tm7.n("audio/opus");
                gs4Var.M = i;
                gs4Var.O = 48000;
                gs4Var.v = a;
                qq4Var.b = new hs4(gs4Var);
                return true;
            }
        } else {
            boolean e = e(s68Var, p);
            hs4 hs4Var = (hs4) qq4Var.b;
            if (e) {
                hs4Var.getClass();
                if (!this.n) {
                    this.n = true;
                    s68Var.O(8);
                    km7 a2 = zyc.a(yu5.r((String[]) def.b(s68Var, false, false).b));
                    if (a2 != null) {
                        gs4 a3 = ((hs4) qq4Var.b).a();
                        a3.l = a2.b(((hs4) qq4Var.b).m);
                        qq4Var.b = new hs4(a3);
                        return true;
                    }
                }
            } else {
                hs4Var.getClass();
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
