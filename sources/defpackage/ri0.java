package defpackage;

import j$.util.Objects;
public class ri0 {
    public static final pi0 d;
    public final oi0 a;
    public final Character b;
    public volatile ri0 c;

    static {
        new qi0("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new qi0("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new ri0("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new ri0("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new pi0(new oi0("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public ri0(oi0 oi0Var, Character ch) {
        boolean z;
        oi0Var.getClass();
        this.a = oi0Var;
        if (ch != null) {
            char charValue = ch.charValue();
            byte[] bArr = oi0Var.g;
            if (charValue < bArr.length && bArr[charValue] != -1) {
                z = false;
                tjf.h(z, "Padding character %s was already in alphabet", ch);
                this.b = ch;
            }
        }
        z = true;
        tjf.h(z, "Padding character %s was already in alphabet", ch);
        this.b = ch;
    }

    public final void a(int i, int i2, StringBuilder sb, byte[] bArr) {
        boolean z;
        tjf.n(i, i + i2, bArr.length);
        oi0 oi0Var = this.a;
        int i3 = oi0Var.f;
        int i4 = oi0Var.d;
        int i5 = 0;
        if (i2 <= i3) {
            z = true;
        } else {
            z = false;
        }
        tjf.f(z);
        long j = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            j = (j | (bArr[i + i6] & 255)) << 8;
        }
        int i7 = ((i2 + 1) << 3) - i4;
        while (i5 < (i2 << 3)) {
            sb.append(oi0Var.b[((int) (j >>> (i7 - i5))) & oi0Var.c]);
            i5 += i4;
        }
        Character ch = this.b;
        if (ch != null) {
            while (i5 < (oi0Var.f << 3)) {
                sb.append(ch.charValue());
                i5 += i4;
            }
        }
    }

    public void b(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        tjf.n(0, i, bArr.length);
        while (i2 < i) {
            oi0 oi0Var = this.a;
            a(i2, Math.min(oi0Var.f, i - i2), sb, bArr);
            i2 += oi0Var.f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ri0) {
            ri0 ri0Var = (ri0) obj;
            if (this.a.equals(ri0Var.a) && Objects.equals(this.b, ri0Var.b)) {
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
        oi0 oi0Var = this.a;
        sb.append(oi0Var);
        if (8 % oi0Var.d != 0) {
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

    public ri0(String str, String str2) {
        this(new oi0(str, str2.toCharArray()), (Character) '=');
    }
}
