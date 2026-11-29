package defpackage;

import java.nio.charset.StandardCharsets;
public abstract class d6f {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static ha9 b(n08 n08Var, boolean z, boolean z2) {
        if (z) {
            c(3, n08Var, false);
        }
        n08Var.y((int) n08Var.r(), StandardCharsets.UTF_8);
        long r = n08Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = n08Var.y((int) n08Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (n08Var.A() & 1) == 0) {
            throw q08.a("framing bit expected to be set", null);
        }
        return new ha9(strArr, (byte) 19);
    }

    public static boolean c(int i, n08 n08Var, boolean z) {
        if (n08Var.a() < 7) {
            if (!z) {
                throw q08.a("too short header: " + n08Var.a(), null);
            }
            return false;
        } else if (n08Var.A() != i) {
            if (!z) {
                throw q08.a("expected header type " + Integer.toHexString(i), null);
            }
            return false;
        } else if (n08Var.A() == 118 && n08Var.A() == 111 && n08Var.A() == 114 && n08Var.A() == 98 && n08Var.A() == 105 && n08Var.A() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw q08.a("expected characters 'vorbis'", null);
        }
    }
}
