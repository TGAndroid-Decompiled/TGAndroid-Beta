package defpackage;

import j$.util.Objects;
public class ah0 {
    public static final yg0 d;
    public final xg0 a;
    public final Character b;
    public volatile ah0 c;

    static {
        new zg0("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new zg0("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new ah0("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new ah0("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new yg0(new xg0("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public ah0(xg0 xg0Var, Character ch) {
        boolean z;
        xg0Var.getClass();
        this.a = xg0Var;
        if (ch != null) {
            char charValue = ch.charValue();
            byte[] bArr = xg0Var.g;
            if (charValue < bArr.length && bArr[charValue] != -1) {
                z = false;
                u4f.h(z, "Padding character %s was already in alphabet", ch);
                this.b = ch;
            }
        }
        z = true;
        u4f.h(z, "Padding character %s was already in alphabet", ch);
        this.b = ch;
    }

    public final void a(int i, int i2, StringBuilder sb, byte[] bArr) {
        boolean z;
        u4f.n(i, i + i2, bArr.length);
        xg0 xg0Var = this.a;
        int i3 = xg0Var.f;
        int i4 = xg0Var.d;
        int i5 = 0;
        if (i2 <= i3) {
            z = true;
        } else {
            z = false;
        }
        u4f.f(z);
        long j = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            j = (j | (bArr[i + i6] & 255)) << 8;
        }
        int i7 = ((i2 + 1) << 3) - i4;
        while (i5 < (i2 << 3)) {
            sb.append(xg0Var.b[((int) (j >>> (i7 - i5))) & xg0Var.c]);
            i5 += i4;
        }
        Character ch = this.b;
        if (ch != null) {
            while (i5 < (xg0Var.f << 3)) {
                sb.append(ch.charValue());
                i5 += i4;
            }
        }
    }

    public void b(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        u4f.n(0, i, bArr.length);
        while (i2 < i) {
            xg0 xg0Var = this.a;
            a(i2, Math.min(xg0Var.f, i - i2), sb, bArr);
            i2 += xg0Var.f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ah0) {
            ah0 ah0Var = (ah0) obj;
            if (this.a.equals(ah0Var.a) && Objects.equals(this.b, ah0Var.b)) {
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
        xg0 xg0Var = this.a;
        sb.append(xg0Var);
        if (8 % xg0Var.d != 0) {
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

    public ah0(String str, String str2) {
        this(new xg0(str, str2.toCharArray()), (Character) '=');
    }
}
