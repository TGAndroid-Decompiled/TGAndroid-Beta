package defpackage;

import java.nio.charset.StandardCharsets;
public abstract class hbf {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static e59 b(l48 l48Var, boolean z, boolean z2) {
        if (z) {
            c(3, l48Var, false);
        }
        l48Var.y((int) l48Var.r(), StandardCharsets.UTF_8);
        long r = l48Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = l48Var.y((int) l48Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (l48Var.A() & 1) == 0) {
            throw o48.a("framing bit expected to be set", null);
        }
        return new e59(strArr, (byte) 22);
    }

    public static boolean c(int i, l48 l48Var, boolean z) {
        if (l48Var.a() < 7) {
            if (!z) {
                throw o48.a("too short header: " + l48Var.a(), null);
            }
            return false;
        } else if (l48Var.A() != i) {
            if (!z) {
                throw o48.a("expected header type " + Integer.toHexString(i), null);
            }
            return false;
        } else if (l48Var.A() == 118 && l48Var.A() == 111 && l48Var.A() == 114 && l48Var.A() == 98 && l48Var.A() == 105 && l48Var.A() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw o48.a("expected characters 'vorbis'", null);
        }
    }
}
