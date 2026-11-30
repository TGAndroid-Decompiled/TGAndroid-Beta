package defpackage;
public final class dae {
    public final byte a;

    public static int a(long j, byte[] bArr, int i, int i2) {
        int i3;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    byte a = b9e.a(j, bArr);
                    byte a2 = b9e.a(j + 1, bArr);
                    dae daeVar = s9e.a;
                    if (i > -12 || a > -65 || a2 > -65) {
                        return -1;
                    }
                    i ^= a << 8;
                    i3 = a2 << 16;
                } else {
                    d85.g();
                    return 0;
                }
            } else {
                byte a3 = b9e.a(j, bArr);
                dae daeVar2 = s9e.a;
                if (i > -12 || a3 > -65) {
                    return -1;
                }
                i3 = a3 << 8;
            }
            return i ^ i3;
        }
        dae daeVar3 = s9e.a;
        if (i > -12) {
            return -1;
        }
        return i;
    }

    public final boolean b(byte[] r22, int r23, int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dae.b(byte[], int, int):boolean");
    }
}
