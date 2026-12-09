package defpackage;

import java.nio.charset.StandardCharsets;
public abstract class hcf {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static wl8 b(z58 z58Var, boolean z, boolean z2) {
        if (z) {
            c(3, z58Var, false);
        }
        z58Var.y((int) z58Var.r(), StandardCharsets.UTF_8);
        long r = z58Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = z58Var.y((int) z58Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (z58Var.A() & 1) == 0) {
            throw c68.a("framing bit expected to be set", null);
        }
        return new wl8(strArr, (byte) 26);
    }

    public static boolean c(int i, z58 z58Var, boolean z) {
        if (z58Var.a() < 7) {
            if (!z) {
                throw c68.a("too short header: " + z58Var.a(), null);
            }
            return false;
        } else if (z58Var.A() != i) {
            if (!z) {
                throw c68.a("expected header type " + Integer.toHexString(i), null);
            }
            return false;
        } else if (z58Var.A() == 118 && z58Var.A() == 111 && z58Var.A() == 114 && z58Var.A() == 98 && z58Var.A() == 105 && z58Var.A() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw c68.a("expected characters 'vorbis'", null);
        }
    }
}
