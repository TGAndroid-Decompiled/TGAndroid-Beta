package defpackage;

import java.util.ArrayDeque;
public final class lg3 {
    public final byte[] a = new byte[8];
    public final ArrayDeque b = new ArrayDeque();
    public final pxc c = new pxc();
    public ci3 d;
    public byte e;
    public int f;
    public long g;

    public final boolean a(defpackage.vg3 r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg3.a(vg3):boolean");
    }

    public final long b(vg3 vg3Var, int i) {
        byte[] bArr = this.a;
        vg3Var.f(bArr, 0, i, false);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }
}
