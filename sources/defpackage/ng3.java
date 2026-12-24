package defpackage;

import java.util.ArrayDeque;
public final class ng3 {
    public final byte[] a = new byte[8];
    public final ArrayDeque b = new ArrayDeque();
    public final xyc c = new xyc();
    public ei3 d;
    public byte e;
    public int f;
    public long g;

    public final boolean a(defpackage.xg3 r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ng3.a(xg3):boolean");
    }

    public final long b(xg3 xg3Var, int i) {
        byte[] bArr = this.a;
        xg3Var.f(bArr, 0, i, false);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }
}
