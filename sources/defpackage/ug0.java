package defpackage;

import j$.util.Objects;
public class ug0 {
    public static final sg0 d;
    public final rg0 a;
    public final Character b;
    public volatile ug0 c;

    static {
        new tg0("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new tg0("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new ug0("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new ug0("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new sg0(new rg0("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public ug0(rg0 rg0Var, Character ch) {
        boolean z;
        rg0Var.getClass();
        this.a = rg0Var;
        if (ch != null) {
            char charValue = ch.charValue();
            byte[] bArr = rg0Var.g;
            if (charValue < bArr.length && bArr[charValue] != -1) {
                z = false;
                v2f.h(z, "Padding character %s was already in alphabet", ch);
                this.b = ch;
            }
        }
        z = true;
        v2f.h(z, "Padding character %s was already in alphabet", ch);
        this.b = ch;
    }

    public final void a(int i, int i2, StringBuilder sb, byte[] bArr) {
        boolean z;
        v2f.n(i, i + i2, bArr.length);
        rg0 rg0Var = this.a;
        int i3 = rg0Var.f;
        int i4 = rg0Var.d;
        int i5 = 0;
        if (i2 <= i3) {
            z = true;
        } else {
            z = false;
        }
        v2f.f(z);
        long j = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            j = (j | (bArr[i + i6] & 255)) << 8;
        }
        int i7 = ((i2 + 1) << 3) - i4;
        while (i5 < (i2 << 3)) {
            sb.append(rg0Var.b[((int) (j >>> (i7 - i5))) & rg0Var.c]);
            i5 += i4;
        }
        Character ch = this.b;
        if (ch != null) {
            while (i5 < (rg0Var.f << 3)) {
                sb.append(ch.charValue());
                i5 += i4;
            }
        }
    }

    public void b(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        v2f.n(0, i, bArr.length);
        while (i2 < i) {
            rg0 rg0Var = this.a;
            a(i2, Math.min(rg0Var.f, i - i2), sb, bArr);
            i2 += rg0Var.f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ug0) {
            ug0 ug0Var = (ug0) obj;
            if (this.a.equals(ug0Var.a) && Objects.equals(this.b, ug0Var.b)) {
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
        rg0 rg0Var = this.a;
        sb.append(rg0Var);
        if (8 % rg0Var.d != 0) {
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

    public ug0(String str, String str2) {
        this(new rg0(str, str2.toCharArray()), (Character) '=');
    }
}
