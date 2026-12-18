package defpackage;

import j$.util.Objects;
public class qh0 {
    public static final oh0 d;
    public final nh0 a;
    public final Character b;
    public volatile qh0 c;

    static {
        new ph0("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new ph0("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new qh0("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new qh0("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new oh0(new nh0("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public qh0(nh0 nh0Var, Character ch) {
        boolean z;
        nh0Var.getClass();
        this.a = nh0Var;
        if (ch != null) {
            char charValue = ch.charValue();
            byte[] bArr = nh0Var.g;
            if (charValue < bArr.length && bArr[charValue] != -1) {
                z = false;
                nif.h(z, "Padding character %s was already in alphabet", ch);
                this.b = ch;
            }
        }
        z = true;
        nif.h(z, "Padding character %s was already in alphabet", ch);
        this.b = ch;
    }

    public final void a(int i, int i2, StringBuilder sb, byte[] bArr) {
        boolean z;
        nif.n(i, i + i2, bArr.length);
        nh0 nh0Var = this.a;
        int i3 = nh0Var.f;
        int i4 = nh0Var.d;
        int i5 = 0;
        if (i2 <= i3) {
            z = true;
        } else {
            z = false;
        }
        nif.f(z);
        long j = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            j = (j | (bArr[i + i6] & 255)) << 8;
        }
        int i7 = ((i2 + 1) << 3) - i4;
        while (i5 < (i2 << 3)) {
            sb.append(nh0Var.b[((int) (j >>> (i7 - i5))) & nh0Var.c]);
            i5 += i4;
        }
        Character ch = this.b;
        if (ch != null) {
            while (i5 < (nh0Var.f << 3)) {
                sb.append(ch.charValue());
                i5 += i4;
            }
        }
    }

    public void b(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        nif.n(0, i, bArr.length);
        while (i2 < i) {
            nh0 nh0Var = this.a;
            a(i2, Math.min(nh0Var.f, i - i2), sb, bArr);
            i2 += nh0Var.f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qh0) {
            qh0 qh0Var = (qh0) obj;
            if (this.a.equals(qh0Var.a) && Objects.equals(this.b, qh0Var.b)) {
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
        nh0 nh0Var = this.a;
        sb.append(nh0Var);
        if (8 % nh0Var.d != 0) {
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

    public qh0(String str, String str2) {
        this(new nh0(str, str2.toCharArray()), (Character) '=');
    }
}
