package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class f48 extends apb {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(m88 m88Var, byte[] bArr) {
        if (m88Var.a() < bArr.length) {
            return false;
        }
        int i = m88Var.b;
        byte[] bArr2 = new byte[bArr.length];
        m88Var.k(0, bArr.length, bArr2);
        m88Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override
    public final long b(m88 m88Var) {
        byte[] bArr = m88Var.a;
        byte b = 0;
        byte b2 = bArr[0];
        if (bArr.length > 1) {
            b = bArr[1];
        }
        return (this.i * v9f.b(b2, b)) / 1000000;
    }

    @Override
    public final boolean c(m88 m88Var, long j, zob zobVar) {
        if (e(m88Var, o)) {
            byte[] copyOf = Arrays.copyOf(m88Var.a, m88Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = v9f.a(copyOf);
            if (((is4) zobVar.b) == null) {
                hs4 hs4Var = new hs4();
                hs4Var.r = yn7.n("audio/ogg");
                hs4Var.s = yn7.n("audio/opus");
                hs4Var.M = i;
                hs4Var.O = 48000;
                hs4Var.v = a;
                zobVar.b = new is4(hs4Var);
                return true;
            }
        } else {
            boolean e = e(m88Var, p);
            is4 is4Var = (is4) zobVar.b;
            if (e) {
                is4Var.getClass();
                if (!this.n) {
                    this.n = true;
                    m88Var.O(8);
                    pn7 a2 = k2d.a(lv5.r((String[]) nhf.b(m88Var, false, false).b));
                    if (a2 != null) {
                        hs4 a3 = ((is4) zobVar.b).a();
                        a3.l = a2.b(((is4) zobVar.b).m);
                        zobVar.b = new is4(a3);
                        return true;
                    }
                }
            } else {
                is4Var.getClass();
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
