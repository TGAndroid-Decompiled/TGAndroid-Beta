package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
public abstract class s54 {
    public static final int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};
    public static final Charset b = StandardCharsets.ISO_8859_1;

    public static void a(java.lang.String r8, defpackage.ml7 r9, defpackage.uk0 r10, java.nio.charset.Charset r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s54.a(java.lang.String, ml7, uk0, java.nio.charset.Charset):void");
    }

    public static defpackage.v9c b(java.lang.String r27, defpackage.x64 r28, java.util.AbstractMap r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s54.b(java.lang.String, x64, java.util.AbstractMap):v9c");
    }

    public static boolean c(String str) {
        byte[] bytes = str.getBytes(tkb.b);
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

    public static boolean d(int i, ulc ulcVar, x64 x64Var) {
        int i2 = ulcVar.d;
        ij0 ij0Var = ulcVar.c[x64Var.ordinal()];
        byte b2 = ij0Var.a;
        int i3 = 0;
        for (tlc tlcVar : (tlc[]) ij0Var.b) {
            i3 += tlcVar.a;
        }
        if (i2 - (i3 * b2) < (i + 7) / 8) {
            return false;
        }
        return true;
    }
}
