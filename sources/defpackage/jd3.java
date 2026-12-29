package defpackage;

import java.util.ArrayDeque;
public final class jd3 {
    public final byte[] a = new byte[8];
    public final ArrayDeque b = new ArrayDeque();
    public final hcf c = new hcf();
    public nk4 d;
    public byte e;
    public int f;
    public long g;

    public final boolean a(defpackage.td3 r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd3.a(td3):boolean");
    }

    public final long b(td3 td3Var, int i) {
        byte[] bArr = this.a;
        td3Var.g(bArr, 0, i, false);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }
}
