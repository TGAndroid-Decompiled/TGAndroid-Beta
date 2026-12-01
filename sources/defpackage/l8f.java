package defpackage;

import java.nio.charset.StandardCharsets;
public abstract class l8f {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static xb9 b(j28 j28Var, boolean z, boolean z2) {
        if (z) {
            c(3, j28Var, false);
        }
        j28Var.y((int) j28Var.r(), StandardCharsets.UTF_8);
        long r = j28Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = j28Var.y((int) j28Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (j28Var.A() & 1) == 0) {
            throw m28.a("framing bit expected to be set", null);
        }
        return new xb9(strArr, (byte) 20);
    }

    public static boolean c(int i, j28 j28Var, boolean z) {
        if (j28Var.a() < 7) {
            if (!z) {
                throw m28.a("too short header: " + j28Var.a(), null);
            }
            return false;
        } else if (j28Var.A() != i) {
            if (!z) {
                throw m28.a("expected header type " + Integer.toHexString(i), null);
            }
            return false;
        } else if (j28Var.A() == 118 && j28Var.A() == 111 && j28Var.A() == 114 && j28Var.A() == 98 && j28Var.A() == 105 && j28Var.A() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw m28.a("expected characters 'vorbis'", null);
        }
    }
}
