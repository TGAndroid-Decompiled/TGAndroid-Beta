package defpackage;

import java.nio.charset.StandardCharsets;
public abstract class nhf {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static k59 b(m88 m88Var, boolean z, boolean z2) {
        if (z) {
            c(3, m88Var, false);
        }
        m88Var.y((int) m88Var.r(), StandardCharsets.UTF_8);
        long r = m88Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = m88Var.y((int) m88Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (m88Var.A() & 1) == 0) {
            throw p88.a("framing bit expected to be set", null);
        }
        return new k59(strArr, (byte) 21);
    }

    public static boolean c(int i, m88 m88Var, boolean z) {
        if (m88Var.a() < 7) {
            if (!z) {
                throw p88.a("too short header: " + m88Var.a(), null);
            }
            return false;
        } else if (m88Var.A() != i) {
            if (!z) {
                throw p88.a("expected header type " + Integer.toHexString(i), null);
            }
            return false;
        } else if (m88Var.A() == 118 && m88Var.A() == 111 && m88Var.A() == 114 && m88Var.A() == 98 && m88Var.A() == 105 && m88Var.A() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw p88.a("expected characters 'vorbis'", null);
        }
    }
}
