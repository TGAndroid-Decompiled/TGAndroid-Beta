package defpackage;

import android.util.Pair;
import j$.util.Objects;
import java.util.Locale;
import java.util.regex.Pattern;
public abstract class mm2 {
    public static final byte[] a = {0, 0, 0, 1};
    public static final String[] b = {"", "A", "B", "C"};
    public static final Pattern c = Pattern.compile("^\\D?(\\d+)$");
    public static final byte[] d = {-75, 0, -112, 0, 1};

    public static String a(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        char c2;
        String str = b[i];
        Integer valueOf = Integer.valueOf(i2);
        Integer valueOf2 = Integer.valueOf(i3);
        if (z) {
            c2 = 'H';
        } else {
            c2 = 'L';
        }
        Object[] objArr = {str, valueOf, valueOf2, Character.valueOf(c2), Integer.valueOf(i4)};
        String str2 = lbf.a;
        StringBuilder sb = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i5 = 0; i5 < length; i5++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i5])));
        }
        return sb.toString();
    }

    public static byte[] b(java.nio.ByteBuffer r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm2.b(java.nio.ByteBuffer):byte[]");
    }

    public static Pair c(et4 et4Var) {
        boolean z;
        lm2 e = e(et4Var);
        if (e != null && (z = e.c)) {
            wyh.q(z);
            Integer valueOf = Integer.valueOf(e.a);
            wyh.q(z);
            return new Pair(valueOf, Integer.valueOf(e.b));
        }
        return null;
    }

    public static defpackage.lm2 d(java.lang.String r12, java.lang.String[] r13, defpackage.xn2 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm2.d(java.lang.String, java.lang.String[], xn2):lm2");
    }

    public static defpackage.lm2 e(defpackage.et4 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm2.e(et4):lm2");
    }

    public static boolean f(et4 et4Var) {
        if (Objects.equals(et4Var.t, "application/x-itut-t35")) {
            for (byte[] bArr : et4Var.w) {
                int length = bArr.length;
                byte[] bArr2 = d;
                if (length >= bArr2.length) {
                    for (int i = 0; i < bArr2.length; i++) {
                        if (bArr[i] == bArr2[i]) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
