package defpackage;

import java.util.ArrayDeque;
public final class id3 {
    public final byte[] a = new byte[8];
    public final ArrayDeque b = new ArrayDeque();
    public final tlc c = new tlc();
    public tm4 d;
    public byte e;
    public int f;
    public long g;

    public final boolean a(defpackage.md3 r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.id3.a(md3):boolean");
    }

    public final long b(md3 md3Var, int i) {
        byte[] bArr = this.a;
        md3Var.c(bArr, 0, i, false);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }
}
