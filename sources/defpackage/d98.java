package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class d98 extends tub {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(jd8 jd8Var, byte[] bArr) {
        if (jd8Var.a() < bArr.length) {
            return false;
        }
        int i = jd8Var.b;
        byte[] bArr2 = new byte[bArr.length];
        jd8Var.k(0, bArr.length, bArr2);
        jd8Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override
    public final long b(jd8 jd8Var) {
        byte[] bArr = jd8Var.a;
        byte b = 0;
        byte b2 = bArr[0];
        if (bArr.length > 1) {
            b = bArr[1];
        }
        return (this.i * lhf.b(b2, b)) / 1000000;
    }

    @Override
    public final boolean c(jd8 jd8Var, long j, iga igaVar) {
        if (e(jd8Var, o)) {
            byte[] copyOf = Arrays.copyOf(jd8Var.a, jd8Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = lhf.a(copyOf);
            if (((ew4) igaVar.b) == null) {
                dw4 dw4Var = new dw4();
                dw4Var.r = ns7.n("audio/ogg");
                dw4Var.s = ns7.n("audio/opus");
                dw4Var.M = i;
                dw4Var.O = 48000;
                dw4Var.v = a;
                igaVar.b = new ew4(dw4Var);
                return true;
            }
        } else {
            boolean e = e(jd8Var, p);
            ew4 ew4Var = (ew4) igaVar.b;
            if (e) {
                ew4Var.getClass();
                if (!this.n) {
                    this.n = true;
                    jd8Var.O(8);
                    es7 a2 = m9d.a(uz5.r((String[]) cpf.b(jd8Var, false, false).b));
                    if (a2 != null) {
                        dw4 a3 = ((ew4) igaVar.b).a();
                        a3.l = a2.b(((ew4) igaVar.b).m);
                        igaVar.b = new ew4(a3);
                        return true;
                    }
                }
            } else {
                ew4Var.getClass();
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
