package defpackage;

import java.util.ArrayDeque;
public final class gd3 {
    public final byte[] a = new byte[8];
    public final ArrayDeque b = new ArrayDeque();
    public final klc c = new klc();
    public w64 d;
    public byte e;
    public int f;
    public long g;

    public final boolean a(defpackage.kd3 r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gd3.a(kd3):boolean");
    }

    public final long b(kd3 kd3Var, int i) {
        byte[] bArr = this.a;
        kd3Var.c(bArr, 0, i, false);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }
}
