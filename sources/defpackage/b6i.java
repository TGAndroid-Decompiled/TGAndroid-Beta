package defpackage;

import java.nio.charset.StandardCharsets;
public abstract class b6i {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static kpf b(r88 r88Var, boolean z, boolean z2) {
        if (z) {
            c(3, r88Var, false);
        }
        r88Var.y((int) r88Var.r(), StandardCharsets.UTF_8);
        long r = r88Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = r88Var.y((int) r88Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (r88Var.A() & 1) == 0) {
            throw u88.a("framing bit expected to be set", null);
        }
        return new kpf(strArr);
    }

    public static boolean c(int i, r88 r88Var, boolean z) {
        if (r88Var.a() < 7) {
            if (!z) {
                throw u88.a("too short header: " + r88Var.a(), null);
            }
            return false;
        } else if (r88Var.A() != i) {
            if (!z) {
                throw u88.a("expected header type " + Integer.toHexString(i), null);
            }
            return false;
        } else if (r88Var.A() == 118 && r88Var.A() == 111 && r88Var.A() == 114 && r88Var.A() == 98 && r88Var.A() == 105 && r88Var.A() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw u88.a("expected characters 'vorbis'", null);
        }
    }
}
