package defpackage;
public final class a3h {
    public final byte a;

    public static int a(long j, byte[] bArr, int i, int i2) {
        int i3;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    byte a = y1h.a(j, bArr);
                    byte a2 = y1h.a(j + 1, bArr);
                    a3h a3hVar = p2h.a;
                    if (i > -12 || a > -65 || a2 > -65) {
                        return -1;
                    }
                    i ^= a << 8;
                    i3 = a2 << 16;
                } else {
                    ua5.i();
                    return 0;
                }
            } else {
                byte a3 = y1h.a(j, bArr);
                a3h a3hVar2 = p2h.a;
                if (i > -12 || a3 > -65) {
                    return -1;
                }
                i3 = a3 << 8;
            }
            return i ^ i3;
        }
        a3h a3hVar3 = p2h.a;
        if (i > -12) {
            return -1;
        }
        return i;
    }

    public final boolean b(byte[] r22, int r23, int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a3h.b(byte[], int, int):boolean");
    }
}
