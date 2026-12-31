package defpackage;

import java.util.ArrayDeque;
public final class ub3 {
    public final byte[] a = new byte[8];
    public final ArrayDeque b = new ArrayDeque();
    public final lkf c = new lkf();
    public b93 d;
    public byte e;
    public int f;
    public long g;

    public final boolean a(defpackage.ec3 r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ub3.a(ec3):boolean");
    }

    public final long b(ec3 ec3Var, int i) {
        byte[] bArr = this.a;
        ec3Var.e(bArr, 0, i, false);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }
}
