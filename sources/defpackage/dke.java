package defpackage;
public final class dke extends oke {
    public dke(java.lang.String r2, java.lang.String r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dke.<init>(java.lang.String, java.lang.String):void");
    }

    @Override
    public final void a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        vdf.b(0, i, bArr.length);
        for (int i3 = i; i3 >= 3; i3 -= 3) {
            int i4 = ((bArr[i2] & 255) << 16) | ((bArr[i2 + 1] & 255) << 8) | (bArr[i2 + 2] & 255);
            rje rjeVar = this.a;
            char[] cArr = rjeVar.b;
            char[] cArr2 = rjeVar.b;
            sb.append(cArr[i4 >>> 18]);
            sb.append(cArr2[(i4 >>> 12) & 63]);
            sb.append(cArr2[(i4 >>> 6) & 63]);
            sb.append(cArr2[i4 & 63]);
            i2 += 3;
        }
        if (i2 < i) {
            b(i2, i - i2, sb, bArr);
        }
    }
}
