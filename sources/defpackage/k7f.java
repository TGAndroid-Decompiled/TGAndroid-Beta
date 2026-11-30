package defpackage;

import java.nio.charset.StandardCharsets;
public abstract class k7f {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static eb9 b(i18 i18Var, boolean z, boolean z2) {
        if (z) {
            c(3, i18Var, false);
        }
        i18Var.y((int) i18Var.r(), StandardCharsets.UTF_8);
        long r = i18Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = i18Var.y((int) i18Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (i18Var.A() & 1) == 0) {
            throw l18.a("framing bit expected to be set", null);
        }
        return new eb9(strArr, (byte) 19);
    }

    public static boolean c(int i, i18 i18Var, boolean z) {
        if (i18Var.a() < 7) {
            if (!z) {
                throw l18.a("too short header: " + i18Var.a(), null);
            }
            return false;
        } else if (i18Var.A() != i) {
            if (!z) {
                throw l18.a("expected header type " + Integer.toHexString(i), null);
            }
            return false;
        } else if (i18Var.A() == 118 && i18Var.A() == 111 && i18Var.A() == 114 && i18Var.A() == 98 && i18Var.A() == 105 && i18Var.A() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw l18.a("expected characters 'vorbis'", null);
        }
    }
}
