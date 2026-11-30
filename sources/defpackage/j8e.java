package defpackage;
public final class j8e {
    public final byte a;

    public static int a(long j, byte[] bArr, int i, int i2) {
        int i3;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    byte a = h7e.a(j, bArr);
                    byte a2 = h7e.a(j + 1, bArr);
                    j8e j8eVar = y7e.a;
                    if (i > -12 || a > -65 || a2 > -65) {
                        return -1;
                    }
                    i ^= a << 8;
                    i3 = a2 << 16;
                } else {
                    kr5.f();
                    return 0;
                }
            } else {
                byte a3 = h7e.a(j, bArr);
                j8e j8eVar2 = y7e.a;
                if (i > -12 || a3 > -65) {
                    return -1;
                }
                i3 = a3 << 8;
            }
            return i ^ i3;
        }
        j8e j8eVar3 = y7e.a;
        if (i > -12) {
            return -1;
        }
        return i;
    }

    public final boolean b(byte[] r22, int r23, int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j8e.b(byte[], int, int):boolean");
    }
}
