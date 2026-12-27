package defpackage;

import java.util.ArrayDeque;
public final class fg3 {
    public final byte[] a = new byte[8];
    public final ArrayDeque b = new ArrayDeque();
    public final die c = new die();
    public bl3 d;
    public byte e;
    public int f;
    public long g;

    public final boolean a(defpackage.pg3 r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg3.a(pg3):boolean");
    }

    public final long b(pg3 pg3Var, int i) {
        byte[] bArr = this.a;
        pg3Var.d(bArr, 0, i, false);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }
}
