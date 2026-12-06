package defpackage;

import java.util.ArrayDeque;
public final class dd3 {
    public final byte[] a = new byte[8];
    public final ArrayDeque b = new ArrayDeque();
    public final zkc c = new zkc();
    public ad3 d;
    public byte e;
    public int f;
    public long g;

    public final boolean a(defpackage.hd3 r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd3.a(hd3):boolean");
    }

    public final long b(hd3 hd3Var, int i) {
        byte[] bArr = this.a;
        hd3Var.c(bArr, 0, i, false);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }
}
