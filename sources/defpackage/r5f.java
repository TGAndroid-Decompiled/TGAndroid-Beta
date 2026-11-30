package defpackage;

import java.nio.charset.StandardCharsets;
public abstract class r5f {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static r29 b(b08 b08Var, boolean z, boolean z2) {
        if (z) {
            c(3, b08Var, false);
        }
        b08Var.y((int) b08Var.r(), StandardCharsets.UTF_8);
        long r = b08Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = b08Var.y((int) b08Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (b08Var.A() & 1) == 0) {
            throw e08.a("framing bit expected to be set", null);
        }
        return new r29(strArr, (byte) 22);
    }

    public static boolean c(int i, b08 b08Var, boolean z) {
        if (b08Var.a() < 7) {
            if (!z) {
                throw e08.a("too short header: " + b08Var.a(), null);
            }
            return false;
        } else if (b08Var.A() != i) {
            if (!z) {
                throw e08.a("expected header type " + Integer.toHexString(i), null);
            }
            return false;
        } else if (b08Var.A() == 118 && b08Var.A() == 111 && b08Var.A() == 114 && b08Var.A() == 98 && b08Var.A() == 105 && b08Var.A() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw e08.a("expected characters 'vorbis'", null);
        }
    }
}
