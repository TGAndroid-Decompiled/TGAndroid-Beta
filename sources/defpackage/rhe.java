package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.math.RoundingMode;
public class rhe {
    public static final ahe d;
    public final uge a;
    public final Character b;
    public volatile rhe c;

    static {
        new ghe("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new ghe("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new rhe("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new rhe("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new ahe(new uge("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public rhe(uge ugeVar, Character ch) {
        this.a = ugeVar;
        if (ch != null) {
            byte[] bArr = ugeVar.g;
            if (bArr.length > 61 && bArr[61] != -1) {
                te6.j(waf.a("Padding character %s was already in alphabet", ch));
                throw null;
            }
        }
        this.b = ch;
    }

    public void a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        uaf.b(0, i, bArr.length);
        while (i2 < i) {
            uge ugeVar = this.a;
            b(i2, Math.min(ugeVar.f, i - i2), sb, bArr);
            i2 += ugeVar.f;
        }
    }

    public final void b(int i, int i2, StringBuilder sb, byte[] bArr) {
        uaf.b(i, i + i2, bArr.length);
        uge ugeVar = this.a;
        int i3 = ugeVar.f;
        int i4 = ugeVar.d;
        if (i2 <= i3) {
            int i5 = 0;
            long j = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                j = (j | (bArr[i + i6] & 255)) << 8;
            }
            int i7 = (i2 + 1) << 3;
            while (i5 < (i2 << 3)) {
                sb.append(ugeVar.b[((int) (j >>> ((i7 - i4) - i5))) & ugeVar.c]);
                i5 += i4;
            }
            if (this.b != null) {
                while (i5 < (ugeVar.f << 3)) {
                    sb.append('=');
                    i5 += i4;
                }
                return;
            }
            return;
        }
        we8.d();
    }

    public final String c(int i, byte[] bArr) {
        uaf.b(0, i, bArr.length);
        uge ugeVar = this.a;
        int i2 = ugeVar.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(ugeVar.e * lcf.a(i, i2));
        try {
            a(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            h27.c(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rhe) {
            rhe rheVar = (rhe) obj;
            if (this.a.equals(rheVar.a) && Objects.equals(this.b, rheVar.b)) {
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
        uge ugeVar = this.a;
        sb.append(ugeVar);
        if (8 % ugeVar.d != 0) {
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

    public rhe(String str, String str2) {
        this(new uge(str, str2.toCharArray()), (Character) '=');
    }
}
