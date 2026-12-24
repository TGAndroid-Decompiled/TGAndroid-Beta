package defpackage;

import j$.util.Objects;
public class fh0 {
    public static final dh0 d;
    public final ch0 a;
    public final Character b;
    public volatile fh0 c;

    static {
        new eh0("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new eh0("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new fh0("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new fh0("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new dh0(new ch0("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public fh0(ch0 ch0Var, Character ch) {
        boolean z;
        ch0Var.getClass();
        this.a = ch0Var;
        if (ch != null) {
            char charValue = ch.charValue();
            byte[] bArr = ch0Var.g;
            if (charValue < bArr.length && bArr[charValue] != -1) {
                z = false;
                vaf.h(z, "Padding character %s was already in alphabet", ch);
                this.b = ch;
            }
        }
        z = true;
        vaf.h(z, "Padding character %s was already in alphabet", ch);
        this.b = ch;
    }

    public final void a(int i, int i2, StringBuilder sb, byte[] bArr) {
        boolean z;
        vaf.n(i, i + i2, bArr.length);
        ch0 ch0Var = this.a;
        int i3 = ch0Var.f;
        int i4 = ch0Var.d;
        int i5 = 0;
        if (i2 <= i3) {
            z = true;
        } else {
            z = false;
        }
        vaf.f(z);
        long j = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            j = (j | (bArr[i + i6] & 255)) << 8;
        }
        int i7 = ((i2 + 1) << 3) - i4;
        while (i5 < (i2 << 3)) {
            sb.append(ch0Var.b[((int) (j >>> (i7 - i5))) & ch0Var.c]);
            i5 += i4;
        }
        Character ch = this.b;
        if (ch != null) {
            while (i5 < (ch0Var.f << 3)) {
                sb.append(ch.charValue());
                i5 += i4;
            }
        }
    }

    public void b(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        vaf.n(0, i, bArr.length);
        while (i2 < i) {
            ch0 ch0Var = this.a;
            a(i2, Math.min(ch0Var.f, i - i2), sb, bArr);
            i2 += ch0Var.f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fh0) {
            fh0 fh0Var = (fh0) obj;
            if (this.a.equals(fh0Var.a) && Objects.equals(this.b, fh0Var.b)) {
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
        ch0 ch0Var = this.a;
        sb.append(ch0Var);
        if (8 % ch0Var.d != 0) {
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

    public fh0(String str, String str2) {
        this(new ch0(str, str2.toCharArray()), (Character) '=');
    }
}
