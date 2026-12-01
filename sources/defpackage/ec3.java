package defpackage;

import java.util.ArrayDeque;
public final class ec3 {
    public final byte[] a = new byte[8];
    public final ArrayDeque b = new ArrayDeque();
    public final iic c = new iic();
    public sq3 d;
    public byte e;
    public int f;
    public long g;

    public final boolean a(defpackage.ic3 r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec3.a(ic3):boolean");
    }

    public final long b(ic3 ic3Var, int i) {
        byte[] bArr = this.a;
        ic3Var.c(bArr, 0, i, false);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }
}
