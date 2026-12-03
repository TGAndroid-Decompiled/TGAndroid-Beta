package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class az7 extends rib {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(d38 d38Var, byte[] bArr) {
        if (d38Var.a() < bArr.length) {
            return false;
        }
        int i = d38Var.b;
        byte[] bArr2 = new byte[bArr.length];
        d38Var.k(0, bArr.length, bArr2);
        d38Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override
    public final long b(d38 d38Var) {
        byte[] bArr = d38Var.a;
        byte b = 0;
        byte b2 = bArr[0];
        if (bArr.length > 1) {
            b = bArr[1];
        }
        return (this.i * x1f.b(b2, b)) / 1000000;
    }

    @Override
    public final boolean c(d38 d38Var, long j, qib qibVar) {
        if (e(d38Var, o)) {
            byte[] copyOf = Arrays.copyOf(d38Var.a, d38Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = x1f.a(copyOf);
            if (((er4) qibVar.b) == null) {
                dr4 dr4Var = new dr4();
                dr4Var.r = jk7.n("audio/ogg");
                dr4Var.s = jk7.n("audio/opus");
                dr4Var.M = i;
                dr4Var.O = 48000;
                dr4Var.v = a;
                qibVar.b = new er4(dr4Var);
                return true;
            }
        } else {
            boolean e = e(d38Var, p);
            er4 er4Var = (er4) qibVar.b;
            if (e) {
                er4Var.getClass();
                if (!this.n) {
                    this.n = true;
                    d38Var.O(8);
                    ak7 a2 = quc.a(ks5.r((String[]) o9f.b(d38Var, false, false).b));
                    if (a2 != null) {
                        dr4 a3 = ((er4) qibVar.b).a();
                        a3.l = a2.b(((er4) qibVar.b).m);
                        qibVar.b = new er4(a3);
                        return true;
                    }
                }
            } else {
                er4Var.getClass();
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
