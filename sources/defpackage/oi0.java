package defpackage;

import j$.util.Objects;
public class oi0 {
    public static final mi0 d;
    public final li0 a;
    public final Character b;
    public volatile oi0 c;

    static {
        new ni0("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new ni0("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new oi0("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new oi0("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new mi0(new li0("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public oi0(li0 li0Var, Character ch) {
        boolean z;
        li0Var.getClass();
        this.a = li0Var;
        if (ch != null) {
            char charValue = ch.charValue();
            byte[] bArr = li0Var.g;
            if (charValue < bArr.length && bArr[charValue] != -1) {
                z = false;
                i4h.h(z, "Padding character %s was already in alphabet", ch);
                this.b = ch;
            }
        }
        z = true;
        i4h.h(z, "Padding character %s was already in alphabet", ch);
        this.b = ch;
    }

    public final void a(int i, int i2, StringBuilder sb, byte[] bArr) {
        boolean z;
        i4h.n(i, i + i2, bArr.length);
        li0 li0Var = this.a;
        int i3 = li0Var.f;
        int i4 = li0Var.d;
        int i5 = 0;
        if (i2 <= i3) {
            z = true;
        } else {
            z = false;
        }
        i4h.f(z);
        long j = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            j = (j | (bArr[i + i6] & 255)) << 8;
        }
        int i7 = ((i2 + 1) << 3) - i4;
        while (i5 < (i2 << 3)) {
            sb.append(li0Var.b[((int) (j >>> (i7 - i5))) & li0Var.c]);
            i5 += i4;
        }
        Character ch = this.b;
        if (ch != null) {
            while (i5 < (li0Var.f << 3)) {
                sb.append(ch.charValue());
                i5 += i4;
            }
        }
    }

    public void b(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        i4h.n(0, i, bArr.length);
        while (i2 < i) {
            li0 li0Var = this.a;
            a(i2, Math.min(li0Var.f, i - i2), sb, bArr);
            i2 += li0Var.f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof oi0) {
            oi0 oi0Var = (oi0) obj;
            if (this.a.equals(oi0Var.a) && Objects.equals(this.b, oi0Var.b)) {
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
        li0 li0Var = this.a;
        sb.append(li0Var);
        if (8 % li0Var.d != 0) {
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

    public oi0(String str, String str2) {
        this(new li0(str, str2.toCharArray()), (Character) '=');
    }
}
