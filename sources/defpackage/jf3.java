package defpackage;

import java.util.ArrayDeque;
public final class jf3 {
    public final byte[] a = new byte[8];
    public final ArrayDeque b = new ArrayDeque();
    public final lwc c = new lwc();
    public ah3 d;
    public byte e;
    public int f;
    public long g;

    public final boolean a(defpackage.tf3 r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jf3.a(tf3):boolean");
    }

    public final long b(tf3 tf3Var, int i) {
        byte[] bArr = this.a;
        tf3Var.f(bArr, 0, i, false);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }
}
