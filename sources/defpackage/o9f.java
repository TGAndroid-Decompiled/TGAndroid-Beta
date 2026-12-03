package defpackage;

import java.nio.charset.StandardCharsets;
public abstract class o9f {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static fw8 b(c38 c38Var, boolean z, boolean z2) {
        if (z) {
            c(3, c38Var, false);
        }
        c38Var.y((int) c38Var.r(), StandardCharsets.UTF_8);
        long r = c38Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = c38Var.y((int) c38Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (c38Var.A() & 1) == 0) {
            throw f38.a("framing bit expected to be set", null);
        }
        return new fw8(strArr, (byte) 22);
    }

    public static boolean c(int i, c38 c38Var, boolean z) {
        if (c38Var.a() < 7) {
            if (!z) {
                throw f38.a("too short header: " + c38Var.a(), null);
            }
            return false;
        } else if (c38Var.A() != i) {
            if (!z) {
                throw f38.a("expected header type " + Integer.toHexString(i), null);
            }
            return false;
        } else if (c38Var.A() == 118 && c38Var.A() == 111 && c38Var.A() == 114 && c38Var.A() == 98 && c38Var.A() == 105 && c38Var.A() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw f38.a("expected characters 'vorbis'", null);
        }
    }
}
