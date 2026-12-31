package defpackage;

import j$.util.Objects;
public class ph0 {
    public static final nh0 d;
    public final mh0 a;
    public final Character b;
    public volatile ph0 c;

    static {
        new oh0("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new oh0("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new ph0("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new ph0("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new nh0(new mh0("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public ph0(mh0 mh0Var, Character ch) {
        boolean z;
        mh0Var.getClass();
        this.a = mh0Var;
        if (ch != null) {
            char charValue = ch.charValue();
            byte[] bArr = mh0Var.g;
            if (charValue < bArr.length && bArr[charValue] != -1) {
                z = false;
                a7i.h(z, "Padding character %s was already in alphabet", ch);
                this.b = ch;
            }
        }
        z = true;
        a7i.h(z, "Padding character %s was already in alphabet", ch);
        this.b = ch;
    }

    public final void a(int i, int i2, StringBuilder sb, byte[] bArr) {
        boolean z;
        a7i.n(i, i + i2, bArr.length);
        mh0 mh0Var = this.a;
        int i3 = mh0Var.f;
        int i4 = mh0Var.d;
        int i5 = 0;
        if (i2 <= i3) {
            z = true;
        } else {
            z = false;
        }
        a7i.f(z);
        long j = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            j = (j | (bArr[i + i6] & 255)) << 8;
        }
        int i7 = ((i2 + 1) << 3) - i4;
        while (i5 < (i2 << 3)) {
            sb.append(mh0Var.b[((int) (j >>> (i7 - i5))) & mh0Var.c]);
            i5 += i4;
        }
        Character ch = this.b;
        if (ch != null) {
            while (i5 < (mh0Var.f << 3)) {
                sb.append(ch.charValue());
                i5 += i4;
            }
        }
    }

    public void b(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        a7i.n(0, i, bArr.length);
        while (i2 < i) {
            mh0 mh0Var = this.a;
            a(i2, Math.min(mh0Var.f, i - i2), sb, bArr);
            i2 += mh0Var.f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ph0) {
            ph0 ph0Var = (ph0) obj;
            if (this.a.equals(ph0Var.a) && Objects.equals(this.b, ph0Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ Objects.hashCode(this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        mh0 mh0Var = this.a;
        sb.append(mh0Var);
        if (8 % mh0Var.d != 0) {
            Character ch = this.b;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public ph0(String str, String str2) {
        this(new mh0(str, str2.toCharArray()), (Character) '=');
    }
}
