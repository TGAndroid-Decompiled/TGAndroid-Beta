package defpackage;

import java.util.ArrayDeque;
public final class hb3 {
    public final byte[] a = new byte[8];
    public final ArrayDeque b = new ArrayDeque();
    public final tfc c = new tfc();
    public e44 d;
    public byte e;
    public int f;
    public long g;

    public final boolean a(defpackage.lb3 r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb3.a(lb3):boolean");
    }

    public final long b(lb3 lb3Var, int i) {
        byte[] bArr = this.a;
        lb3Var.c(bArr, 0, i, false);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }
}
