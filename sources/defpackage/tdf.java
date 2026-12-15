package defpackage;

import java.nio.charset.StandardCharsets;
public abstract class tdf {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static o89 b(p68 p68Var, boolean z, boolean z2) {
        if (z) {
            c(3, p68Var, false);
        }
        p68Var.y((int) p68Var.r(), StandardCharsets.UTF_8);
        long r = p68Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = p68Var.y((int) p68Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (p68Var.A() & 1) == 0) {
            throw s68.a("framing bit expected to be set", null);
        }
        return new o89(strArr, (byte) 20);
    }

    public static boolean c(int i, p68 p68Var, boolean z) {
        if (p68Var.a() < 7) {
            if (!z) {
                throw s68.a("too short header: " + p68Var.a(), null);
            }
            return false;
        } else if (p68Var.A() != i) {
            if (!z) {
                throw s68.a("expected header type " + Integer.toHexString(i), null);
            }
            return false;
        } else if (p68Var.A() == 118 && p68Var.A() == 111 && p68Var.A() == 114 && p68Var.A() == 98 && p68Var.A() == 105 && p68Var.A() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw s68.a("expected characters 'vorbis'", null);
        }
    }
}
