package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.math.RoundingMode;
public class uie {
    public static final die d;
    public final xhe a;
    public final Character b;
    public volatile uie c;

    static {
        new jie("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new jie("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new uie("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new uie("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new die(new xhe("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public uie(xhe xheVar, Character ch) {
        this.a = xheVar;
        if (ch != null) {
            byte[] bArr = xheVar.g;
            if (bArr.length > 61 && bArr[61] != -1) {
                of6.i(acf.a("Padding character %s was already in alphabet", ch));
                throw null;
            }
        }
        this.b = ch;
    }

    public void a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        ybf.b(0, i, bArr.length);
        while (i2 < i) {
            xhe xheVar = this.a;
            b(i2, Math.min(xheVar.f, i - i2), sb, bArr);
            i2 += xheVar.f;
        }
    }

    public final void b(int i, int i2, StringBuilder sb, byte[] bArr) {
        ybf.b(i, i + i2, bArr.length);
        xhe xheVar = this.a;
        int i3 = xheVar.f;
        int i4 = xheVar.d;
        if (i2 <= i3) {
            int i5 = 0;
            long j = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                j = (j | (bArr[i + i6] & 255)) << 8;
            }
            int i7 = (i2 + 1) << 3;
            while (i5 < (i2 << 3)) {
                sb.append(xheVar.b[((int) (j >>> ((i7 - i4) - i5))) & xheVar.c]);
                i5 += i4;
            }
            if (this.b != null) {
                while (i5 < (xheVar.f << 3)) {
                    sb.append('=');
                    i5 += i4;
                }
                return;
            }
            return;
        }
        zf8.d();
    }

    public final String c(int i, byte[] bArr) {
        ybf.b(0, i, bArr.length);
        xhe xheVar = this.a;
        int i2 = xheVar.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(xheVar.e * pdf.a(i, i2));
        try {
            a(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            b37.c(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof uie) {
            uie uieVar = (uie) obj;
            if (this.a.equals(uieVar.a) && Objects.equals(this.b, uieVar.b)) {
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
        xhe xheVar = this.a;
        sb.append(xheVar);
        if (8 % xheVar.d != 0) {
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

    public uie(String str, String str2) {
        this(new xhe(str, str2.toCharArray()), (Character) '=');
    }
}
