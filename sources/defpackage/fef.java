package defpackage;

import java.nio.charset.StandardCharsets;
public abstract class fef {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static s89 b(t68 t68Var, boolean z, boolean z2) {
        if (z) {
            c(3, t68Var, false);
        }
        t68Var.y((int) t68Var.r(), StandardCharsets.UTF_8);
        long r = t68Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = t68Var.y((int) t68Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (t68Var.A() & 1) == 0) {
            throw w68.a("framing bit expected to be set", null);
        }
        return new s89(strArr, (byte) 20);
    }

    public static boolean c(int i, t68 t68Var, boolean z) {
        if (t68Var.a() < 7) {
            if (!z) {
                throw w68.a("too short header: " + t68Var.a(), null);
            }
            return false;
        } else if (t68Var.A() != i) {
            if (!z) {
                throw w68.a("expected header type " + Integer.toHexString(i), null);
            }
            return false;
        } else if (t68Var.A() == 118 && t68Var.A() == 111 && t68Var.A() == 114 && t68Var.A() == 98 && t68Var.A() == 105 && t68Var.A() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw w68.a("expected characters 'vorbis'", null);
        }
    }
}
