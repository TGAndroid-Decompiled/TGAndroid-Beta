package defpackage;

import java.nio.charset.StandardCharsets;
public abstract class dbh {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static g9a b(te8 te8Var, boolean z, boolean z2) {
        if (z) {
            c(3, te8Var, false);
        }
        te8Var.y((int) te8Var.r(), StandardCharsets.UTF_8);
        long r = te8Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = te8Var.y((int) te8Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (te8Var.A() & 1) == 0) {
            throw we8.a("framing bit expected to be set", null);
        }
        return new g9a(strArr, (byte) 15);
    }

    public static boolean c(int i, te8 te8Var, boolean z) {
        if (te8Var.a() < 7) {
            if (!z) {
                throw we8.a("too short header: " + te8Var.a(), null);
            }
            return false;
        } else if (te8Var.A() != i) {
            if (!z) {
                throw we8.a("expected header type " + Integer.toHexString(i), null);
            }
            return false;
        } else if (te8Var.A() == 118 && te8Var.A() == 111 && te8Var.A() == 114 && te8Var.A() == 98 && te8Var.A() == 105 && te8Var.A() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw we8.a("expected characters 'vorbis'", null);
        }
    }
}
