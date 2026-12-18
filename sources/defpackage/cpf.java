package defpackage;

import java.nio.charset.StandardCharsets;
public abstract class cpf {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static it8 b(jd8 jd8Var, boolean z, boolean z2) {
        if (z) {
            c(3, jd8Var, false);
        }
        jd8Var.y((int) jd8Var.r(), StandardCharsets.UTF_8);
        long r = jd8Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = jd8Var.y((int) jd8Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (jd8Var.A() & 1) == 0) {
            throw md8.a("framing bit expected to be set", null);
        }
        return new it8(strArr, (byte) 28);
    }

    public static boolean c(int i, jd8 jd8Var, boolean z) {
        if (jd8Var.a() < 7) {
            if (!z) {
                throw md8.a("too short header: " + jd8Var.a(), null);
            }
            return false;
        } else if (jd8Var.A() != i) {
            if (!z) {
                throw md8.a("expected header type " + Integer.toHexString(i), null);
            }
            return false;
        } else if (jd8Var.A() == 118 && jd8Var.A() == 111 && jd8Var.A() == 114 && jd8Var.A() == 98 && jd8Var.A() == 105 && jd8Var.A() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw md8.a("expected characters 'vorbis'", null);
        }
    }
}
