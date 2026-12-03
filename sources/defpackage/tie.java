package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.math.RoundingMode;
public class tie {
    public static final cie d;
    public final whe a;
    public final Character b;
    public volatile tie c;

    static {
        new iie("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new iie("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new tie("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new tie("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new cie(new whe("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public tie(whe wheVar, Character ch) {
        this.a = wheVar;
        if (ch != null) {
            byte[] bArr = wheVar.g;
            if (bArr.length > 61 && bArr[61] != -1) {
                nf6.i(zbf.a("Padding character %s was already in alphabet", ch));
                throw null;
            }
        }
        this.b = ch;
    }

    public void a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        xbf.b(0, i, bArr.length);
        while (i2 < i) {
            whe wheVar = this.a;
            b(i2, Math.min(wheVar.f, i - i2), sb, bArr);
            i2 += wheVar.f;
        }
    }

    public final void b(int i, int i2, StringBuilder sb, byte[] bArr) {
        xbf.b(i, i + i2, bArr.length);
        whe wheVar = this.a;
        int i3 = wheVar.f;
        int i4 = wheVar.d;
        if (i2 <= i3) {
            int i5 = 0;
            long j = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                j = (j | (bArr[i + i6] & 255)) << 8;
            }
            int i7 = (i2 + 1) << 3;
            while (i5 < (i2 << 3)) {
                sb.append(wheVar.b[((int) (j >>> ((i7 - i4) - i5))) & wheVar.c]);
                i5 += i4;
            }
            if (this.b != null) {
                while (i5 < (wheVar.f << 3)) {
                    sb.append('=');
                    i5 += i4;
                }
                return;
            }
            return;
        }
        yf8.d();
    }

    public final String c(int i, byte[] bArr) {
        xbf.b(0, i, bArr.length);
        whe wheVar = this.a;
        int i2 = wheVar.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(wheVar.e * odf.a(i, i2));
        try {
            a(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            a37.c(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tie) {
            tie tieVar = (tie) obj;
            if (this.a.equals(tieVar.a) && Objects.equals(this.b, tieVar.b)) {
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
        whe wheVar = this.a;
        sb.append(wheVar);
        if (8 % wheVar.d != 0) {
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

    public tie(String str, String str2) {
        this(new whe(str, str2.toCharArray()), (Character) '=');
    }
}
