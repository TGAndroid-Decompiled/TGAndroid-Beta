package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class hw7 extends vfb {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(n08 n08Var, byte[] bArr) {
        if (n08Var.a() < bArr.length) {
            return false;
        }
        int i = n08Var.b;
        byte[] bArr2 = new byte[bArr.length];
        n08Var.k(0, bArr.length, bArr2);
        n08Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override
    public final long b(n08 n08Var) {
        byte[] bArr = n08Var.a;
        byte b = 0;
        byte b2 = bArr[0];
        if (bArr.length > 1) {
            b = bArr[1];
        }
        return (this.i * lye.b(b2, b)) / 1000000;
    }

    @Override
    public final boolean c(n08 n08Var, long j, ufb ufbVar) {
        if (e(n08Var, o)) {
            byte[] copyOf = Arrays.copyOf(n08Var.a, n08Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = lye.a(copyOf);
            if (((np4) ufbVar.b) == null) {
                mp4 mp4Var = new mp4();
                mp4Var.r = hi7.n("audio/ogg");
                mp4Var.s = hi7.n("audio/opus");
                mp4Var.M = i;
                mp4Var.O = 48000;
                mp4Var.v = a;
                ufbVar.b = new np4(mp4Var);
                return true;
            }
        } else {
            boolean e = e(n08Var, p);
            np4 np4Var = (np4) ufbVar.b;
            if (e) {
                np4Var.getClass();
                if (!this.n) {
                    this.n = true;
                    n08Var.O(8);
                    yh7 a2 = qrc.a(kq5.r((String[]) d6f.b(n08Var, false, false).b));
                    if (a2 != null) {
                        mp4 a3 = ((np4) ufbVar.b).a();
                        a3.l = a2.b(((np4) ufbVar.b).m);
                        ufbVar.b = new np4(a3);
                        return true;
                    }
                }
            } else {
                np4Var.getClass();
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
