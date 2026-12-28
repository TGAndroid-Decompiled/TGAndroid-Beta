package defpackage;

import java.nio.charset.StandardCharsets;
public abstract class j2i {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static qlf b(z68 z68Var, boolean z, boolean z2) {
        if (z) {
            c(3, z68Var, false);
        }
        z68Var.y((int) z68Var.r(), StandardCharsets.UTF_8);
        long r = z68Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = z68Var.y((int) z68Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (z68Var.A() & 1) == 0) {
            throw c78.a("framing bit expected to be set", null);
        }
        return new qlf(strArr);
    }

    public static boolean c(int i, z68 z68Var, boolean z) {
        if (z68Var.a() < 7) {
            if (!z) {
                throw c78.a("too short header: " + z68Var.a(), null);
            }
            return false;
        } else if (z68Var.A() != i) {
            if (!z) {
                throw c78.a("expected header type " + Integer.toHexString(i), null);
            }
            return false;
        } else if (z68Var.A() == 118 && z68Var.A() == 111 && z68Var.A() == 114 && z68Var.A() == 98 && z68Var.A() == 105 && z68Var.A() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw c78.a("expected characters 'vorbis'", null);
        }
    }
}
