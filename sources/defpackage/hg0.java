package defpackage;

import j$.util.Objects;
public class hg0 {
    public static final fg0 d;
    public final eg0 a;
    public final Character b;
    public volatile hg0 c;

    static {
        new gg0("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new gg0("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new hg0("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new hg0("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new fg0(new eg0("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public hg0(eg0 eg0Var, Character ch) {
        boolean z;
        eg0Var.getClass();
        this.a = eg0Var;
        if (ch != null) {
            char charValue = ch.charValue();
            byte[] bArr = eg0Var.g;
            if (charValue < bArr.length && bArr[charValue] != -1) {
                z = false;
                x1f.h(z, "Padding character %s was already in alphabet", ch);
                this.b = ch;
            }
        }
        z = true;
        x1f.h(z, "Padding character %s was already in alphabet", ch);
        this.b = ch;
    }

    public final void a(int i, int i2, StringBuilder sb, byte[] bArr) {
        boolean z;
        x1f.n(i, i + i2, bArr.length);
        eg0 eg0Var = this.a;
        int i3 = eg0Var.f;
        int i4 = eg0Var.d;
        int i5 = 0;
        if (i2 <= i3) {
            z = true;
        } else {
            z = false;
        }
        x1f.f(z);
        long j = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            j = (j | (bArr[i + i6] & 255)) << 8;
        }
        int i7 = ((i2 + 1) << 3) - i4;
        while (i5 < (i2 << 3)) {
            sb.append(eg0Var.b[((int) (j >>> (i7 - i5))) & eg0Var.c]);
            i5 += i4;
        }
        Character ch = this.b;
        if (ch != null) {
            while (i5 < (eg0Var.f << 3)) {
                sb.append(ch.charValue());
                i5 += i4;
            }
        }
    }

    public void b(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        x1f.n(0, i, bArr.length);
        while (i2 < i) {
            eg0 eg0Var = this.a;
            a(i2, Math.min(eg0Var.f, i - i2), sb, bArr);
            i2 += eg0Var.f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hg0) {
            hg0 hg0Var = (hg0) obj;
            if (this.a.equals(hg0Var.a) && Objects.equals(this.b, hg0Var.b)) {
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
        eg0 eg0Var = this.a;
        sb.append(eg0Var);
        if (8 % eg0Var.d != 0) {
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

    public hg0(String str, String str2) {
        this(new eg0(str, str2.toCharArray()), (Character) '=');
    }
}
