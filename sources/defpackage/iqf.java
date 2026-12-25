package defpackage;

import java.nio.charset.StandardCharsets;
public abstract class iqf {
    public static bqf a;

    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static dv8 b(yd8 yd8Var, boolean z, boolean z2) {
        if (z) {
            c(3, yd8Var, false);
        }
        yd8Var.y((int) yd8Var.r(), StandardCharsets.UTF_8);
        long r = yd8Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = yd8Var.y((int) yd8Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (yd8Var.A() & 1) == 0) {
            throw be8.a("framing bit expected to be set", null);
        }
        return new dv8(strArr, (byte) 29);
    }

    public static boolean c(int i, yd8 yd8Var, boolean z) {
        if (yd8Var.a() < 7) {
            if (!z) {
                throw be8.a("too short header: " + yd8Var.a(), null);
            }
            return false;
        } else if (yd8Var.A() != i) {
            if (!z) {
                throw be8.a("expected header type " + Integer.toHexString(i), null);
            }
            return false;
        } else if (yd8Var.A() == 118 && yd8Var.A() == 111 && yd8Var.A() == 114 && yd8Var.A() == 98 && yd8Var.A() == 105 && yd8Var.A() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw be8.a("expected characters 'vorbis'", null);
        }
    }

    public static synchronized xof d(lnf lnfVar) {
        xof xofVar;
        synchronized (iqf.class) {
            bqf bqfVar = a;
            if (bqfVar == null) {
                bqfVar = new bqf((byte) 0);
                a = bqfVar;
            }
            xofVar = (xof) bqfVar.c(lnfVar);
        }
        return xofVar;
    }
}
