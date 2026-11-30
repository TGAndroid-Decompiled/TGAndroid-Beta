package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class fx7 extends sgb {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(i18 i18Var, byte[] bArr) {
        if (i18Var.a() < bArr.length) {
            return false;
        }
        int i = i18Var.b;
        byte[] bArr2 = new byte[bArr.length];
        i18Var.k(0, bArr.length, bArr2);
        i18Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override
    public final long b(i18 i18Var) {
        byte[] bArr = i18Var.a;
        byte b = 0;
        byte b2 = bArr[0];
        if (bArr.length > 1) {
            b = bArr[1];
        }
        return (this.i * tze.b(b2, b)) / 1000000;
    }

    @Override
    public final boolean c(i18 i18Var, long j, gbb gbbVar) {
        if (e(i18Var, o)) {
            byte[] copyOf = Arrays.copyOf(i18Var.a, i18Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = tze.a(copyOf);
            if (((np4) gbbVar.b) == null) {
                mp4 mp4Var = new mp4();
                mp4Var.r = oi7.n("audio/ogg");
                mp4Var.s = oi7.n("audio/opus");
                mp4Var.M = i;
                mp4Var.O = 48000;
                mp4Var.v = a;
                gbbVar.b = new np4(mp4Var);
                return true;
            }
        } else {
            boolean e = e(i18Var, p);
            np4 np4Var = (np4) gbbVar.b;
            if (e) {
                np4Var.getClass();
                if (!this.n) {
                    this.n = true;
                    i18Var.O(8);
                    fi7 a2 = qsc.a(sq5.r((String[]) k7f.b(i18Var, false, false).b));
                    if (a2 != null) {
                        mp4 a3 = ((np4) gbbVar.b).a();
                        a3.l = a2.b(((np4) gbbVar.b).m);
                        gbbVar.b = new np4(a3);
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
