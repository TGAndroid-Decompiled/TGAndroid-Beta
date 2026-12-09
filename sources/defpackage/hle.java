package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.math.RoundingMode;
public class hle {
    public static final qke d;
    public final kke a;
    public final Character b;
    public volatile hle c;

    static {
        new wke("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new wke("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new hle("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new hle("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new qke(new kke("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public hle(kke kkeVar, Character ch) {
        this.a = kkeVar;
        if (ch != null) {
            byte[] bArr = kkeVar.g;
            if (bArr.length > 61 && bArr[61] != -1) {
                jh6.j(qef.a("Padding character %s was already in alphabet", ch));
                throw null;
            }
        }
        this.b = ch;
    }

    public void a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        pef.b(0, i, bArr.length);
        while (i2 < i) {
            kke kkeVar = this.a;
            b(i2, Math.min(kkeVar.f, i - i2), sb, bArr);
            i2 += kkeVar.f;
        }
    }

    public final void b(int i, int i2, StringBuilder sb, byte[] bArr) {
        pef.b(i, i + i2, bArr.length);
        kke kkeVar = this.a;
        int i3 = kkeVar.f;
        int i4 = kkeVar.d;
        if (i2 <= i3) {
            int i5 = 0;
            long j = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                j = (j | (bArr[i + i6] & 255)) << 8;
            }
            int i7 = (i2 + 1) << 3;
            while (i5 < (i2 << 3)) {
                sb.append(kkeVar.b[((int) (j >>> ((i7 - i4) - i5))) & kkeVar.c]);
                i5 += i4;
            }
            if (this.b != null) {
                while (i5 < (kkeVar.f << 3)) {
                    sb.append('=');
                    i5 += i4;
                }
                return;
            }
            return;
        }
        mc8.i();
    }

    public final String c(int i, byte[] bArr) {
        pef.b(0, i, bArr.length);
        kke kkeVar = this.a;
        int i2 = kkeVar.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(kkeVar.e * hgf.a(i, i2));
        try {
            a(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            w47.b(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hle) {
            hle hleVar = (hle) obj;
            if (this.a.equals(hleVar.a) && Objects.equals(this.b, hleVar.b)) {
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
        kke kkeVar = this.a;
        sb.append(kkeVar);
        if (8 % kkeVar.d != 0) {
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

    public hle(String str, String str2) {
        this(new kke(str, str2.toCharArray()), (Character) '=');
    }
}
