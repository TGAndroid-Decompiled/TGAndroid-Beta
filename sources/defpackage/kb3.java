package defpackage;

import java.util.ArrayDeque;
public final class kb3 {
    public final byte[] a = new byte[8];
    public final ArrayDeque b = new ArrayDeque();
    public final ahc c = new ahc();
    public zh4 d;
    public byte e;
    public int f;
    public long g;

    public final boolean a(defpackage.ob3 r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kb3.a(ob3):boolean");
    }

    public final long b(ob3 ob3Var, int i) {
        byte[] bArr = this.a;
        ob3Var.c(bArr, 0, i, false);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }
}
