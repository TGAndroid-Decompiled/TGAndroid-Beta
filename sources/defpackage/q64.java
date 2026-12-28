package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
public abstract class q64 {
    public static final int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};
    public static final Charset b = StandardCharsets.ISO_8859_1;

    public static void a(java.lang.String r8, defpackage.en7 r9, defpackage.nl0 r10, java.nio.charset.Charset r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q64.a(java.lang.String, en7, nl0, java.nio.charset.Charset):void");
    }

    public static defpackage.gxe b(java.lang.String r28, defpackage.x74 r29, java.util.AbstractMap r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q64.b(java.lang.String, x74, java.util.AbstractMap):gxe");
    }

    public static boolean c(String str) {
        Charset charset = glb.b;
        if (charset == null) {
            return false;
        }
        byte[] bytes = str.getBytes(charset);
        int length = bytes.length;
        if (length % 2 != 0) {
            return false;
        }
        for (int i = 0; i < length; i += 2) {
            int i2 = bytes[i] & 255;
            if ((i2 < 129 || i2 > 159) && (i2 < 224 || i2 > 235)) {
                return false;
            }
        }
        return true;
    }

    public static boolean d(int i, l9f l9fVar, x74 x74Var) {
        int i2 = l9fVar.d;
        thg thgVar = l9fVar.c[x74Var.ordinal()];
        byte b2 = thgVar.a;
        int i3 = 0;
        for (k9f k9fVar : (k9f[]) thgVar.b) {
            i3 += k9fVar.a;
        }
        if (i2 - (i3 * b2) < (i + 7) / 8) {
            return false;
        }
        return true;
    }
}
