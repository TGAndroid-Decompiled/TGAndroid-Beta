package defpackage;
public final class ake {
    public final byte a;

    public static int a(long j, byte[] bArr, int i, int i2) {
        int i3;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    byte a = yie.a(j, bArr);
                    byte a2 = yie.a(j + 1, bArr);
                    ake akeVar = pje.a;
                    if (i > -12 || a > -65 || a2 > -65) {
                        return -1;
                    }
                    i ^= a << 8;
                    i3 = a2 << 16;
                } else {
                    ad5.h();
                    return 0;
                }
            } else {
                byte a3 = yie.a(j, bArr);
                ake akeVar2 = pje.a;
                if (i > -12 || a3 > -65) {
                    return -1;
                }
                i3 = a3 << 8;
            }
            return i ^ i3;
        }
        ake akeVar3 = pje.a;
        if (i > -12) {
            return -1;
        }
        return i;
    }

    public final boolean b(byte[] r22, int r23, int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ake.b(byte[], int, int):boolean");
    }
}
