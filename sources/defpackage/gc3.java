package defpackage;

import java.util.ArrayDeque;
public final class gc3 {
    public final byte[] a = new byte[8];
    public final ArrayDeque b = new ArrayDeque();
    public final egc c = new egc();
    public ci4 d;
    public byte e;
    public int f;
    public long g;

    public final boolean a(defpackage.kc3 r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gc3.a(kc3):boolean");
    }

    public final long b(kc3 kc3Var, int i) {
        byte[] bArr = this.a;
        kc3Var.c(bArr, 0, i, false);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }
}
