package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.math.RoundingMode;
public class idh {
    public static final rch d;
    public final lch a;
    public final Character b;
    public volatile idh c;

    static {
        new xch("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new xch("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new idh("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new idh("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new rch(new lch("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public idh(lch lchVar, Character ch) {
        this.a = lchVar;
        if (ch != null) {
            byte[] bArr = lchVar.g;
            if (bArr.length > 61 && bArr[61] != -1) {
                ej6.j(r7i.a("Padding character %s was already in alphabet", ch));
                throw null;
            }
        }
        this.b = ch;
    }

    public void a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        q7i.b(0, i, bArr.length);
        while (i2 < i) {
            lch lchVar = this.a;
            b(i2, Math.min(lchVar.f, i - i2), sb, bArr);
            i2 += lchVar.f;
        }
    }

    public final void b(int i, int i2, StringBuilder sb, byte[] bArr) {
        q7i.b(i, i + i2, bArr.length);
        lch lchVar = this.a;
        int i3 = lchVar.f;
        int i4 = lchVar.d;
        if (i2 <= i3) {
            int i5 = 0;
            long j = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                j = (j | (bArr[i + i6] & 255)) << 8;
            }
            int i7 = (i2 + 1) << 3;
            while (i5 < (i2 << 3)) {
                sb.append(lchVar.b[((int) (j >>> ((i7 - i4) - i5))) & lchVar.c]);
                i5 += i4;
            }
            if (this.b != null) {
                while (i5 < (lchVar.f << 3)) {
                    sb.append('=');
                    i5 += i4;
                }
                return;
            }
            return;
        }
        s98.d();
    }

    public final String c(int i, byte[] bArr) {
        q7i.b(0, i, bArr.length);
        lch lchVar = this.a;
        int i2 = lchVar.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(lchVar.e * oai.a(i, i2));
        try {
            a(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            dn7.j(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof idh) {
            idh idhVar = (idh) obj;
            if (this.a.equals(idhVar.a) && Objects.equals(this.b, idhVar.b)) {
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
        lch lchVar = this.a;
        sb.append(lchVar);
        if (8 % lchVar.d != 0) {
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

    public idh(String str, String str2) {
        this(new lch(str, str2.toCharArray()), (Character) '=');
    }
}
