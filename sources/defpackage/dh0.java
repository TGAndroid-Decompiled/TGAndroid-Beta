package defpackage;
public final class dh0 extends fh0 {
    public final char[] e;

    public dh0(ch0 ch0Var) {
        super(ch0Var, (Character) null);
        boolean z;
        this.e = new char[512];
        char[] cArr = ch0Var.b;
        if (cArr.length == 16) {
            z = true;
        } else {
            z = false;
        }
        vaf.f(z);
        for (int i = 0; i < 256; i++) {
            char[] cArr2 = this.e;
            cArr2[i] = cArr[i >>> 4];
            cArr2[i | 256] = cArr[i & 15];
        }
    }

    @Override
    public final void b(StringBuilder sb, byte[] bArr, int i) {
        vaf.n(0, i, bArr.length);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = bArr[i2] & 255;
            char[] cArr = this.e;
            sb.append(cArr[i3]);
            sb.append(cArr[i3 | 256]);
        }
    }
}
