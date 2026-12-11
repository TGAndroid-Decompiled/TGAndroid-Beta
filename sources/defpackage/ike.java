package defpackage;
public final class ike extends zke {
    public final char[] e;

    public ike(cke ckeVar) {
        super(ckeVar, (Character) null);
        this.e = new char[512];
        if (ckeVar.b.length == 16) {
            for (int i = 0; i < 256; i++) {
                char[] cArr = this.e;
                char[] cArr2 = ckeVar.b;
                cArr[i] = cArr2[i >>> 4];
                cArr[i | 256] = cArr2[i & 15];
            }
            return;
        }
        dc8.i();
        throw null;
    }

    @Override
    public final void a(StringBuilder sb, byte[] bArr, int i) {
        hef.b(0, i, bArr.length);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = bArr[i2] & 255;
            char[] cArr = this.e;
            sb.append(cArr[i3]);
            sb.append(cArr[i3 | 256]);
        }
    }
}
