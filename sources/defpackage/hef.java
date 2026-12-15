package defpackage;

import java.nio.charset.StandardCharsets;
public abstract class hef {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static u89 b(v68 v68Var, boolean z, boolean z2) {
        if (z) {
            c(3, v68Var, false);
        }
        v68Var.y((int) v68Var.r(), StandardCharsets.UTF_8);
        long r = v68Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = v68Var.y((int) v68Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (v68Var.A() & 1) == 0) {
            throw y68.a("framing bit expected to be set", null);
        }
        return new u89(strArr, (byte) 20);
    }

    public static boolean c(int i, v68 v68Var, boolean z) {
        if (v68Var.a() < 7) {
            if (!z) {
                throw y68.a("too short header: " + v68Var.a(), null);
            }
            return false;
        } else if (v68Var.A() != i) {
            if (!z) {
                throw y68.a("expected header type " + Integer.toHexString(i), null);
            }
            return false;
        } else if (v68Var.A() == 118 && v68Var.A() == 111 && v68Var.A() == 114 && v68Var.A() == 98 && v68Var.A() == 105 && v68Var.A() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw y68.a("expected characters 'vorbis'", null);
        }
    }
}
