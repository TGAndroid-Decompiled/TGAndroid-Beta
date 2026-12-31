package defpackage;
public final class nh0 extends ph0 {
    public final char[] e;

    public nh0(mh0 mh0Var) {
        super(mh0Var, (Character) null);
        boolean z;
        this.e = new char[512];
        char[] cArr = mh0Var.b;
        if (cArr.length == 16) {
            z = true;
        } else {
            z = false;
        }
        a7i.f(z);
        for (int i = 0; i < 256; i++) {
            char[] cArr2 = this.e;
            cArr2[i] = cArr[i >>> 4];
            cArr2[i | 256] = cArr[i & 15];
        }
    }

    @Override
    public final void b(StringBuilder sb, byte[] bArr, int i) {
        a7i.n(0, i, bArr.length);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = bArr[i2] & 255;
            char[] cArr = this.e;
            sb.append(cArr[i3]);
            sb.append(cArr[i3 | 256]);
        }
    }
}
