package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.math.RoundingMode;
public class uhe {
    public static final dhe d;
    public final xge a;
    public final Character b;
    public volatile uhe c;

    static {
        new jhe("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new jhe("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new uhe("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new uhe("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new dhe(new xge("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public uhe(xge xgeVar, Character ch) {
        this.a = xgeVar;
        if (ch != null) {
            byte[] bArr = xgeVar.g;
            if (bArr.length > 61 && bArr[61] != -1) {
                ue6.j(zaf.a("Padding character %s was already in alphabet", ch));
                throw null;
            }
        }
        this.b = ch;
    }

    public void a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        xaf.b(0, i, bArr.length);
        while (i2 < i) {
            xge xgeVar = this.a;
            b(i2, Math.min(xgeVar.f, i - i2), sb, bArr);
            i2 += xgeVar.f;
        }
    }

    public final void b(int i, int i2, StringBuilder sb, byte[] bArr) {
        xaf.b(i, i + i2, bArr.length);
        xge xgeVar = this.a;
        int i3 = xgeVar.f;
        int i4 = xgeVar.d;
        if (i2 <= i3) {
            int i5 = 0;
            long j = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                j = (j | (bArr[i + i6] & 255)) << 8;
            }
            int i7 = (i2 + 1) << 3;
            while (i5 < (i2 << 3)) {
                sb.append(xgeVar.b[((int) (j >>> ((i7 - i4) - i5))) & xgeVar.c]);
                i5 += i4;
            }
            if (this.b != null) {
                while (i5 < (xgeVar.f << 3)) {
                    sb.append('=');
                    i5 += i4;
                }
                return;
            }
            return;
        }
        ze8.d();
    }

    public final String c(int i, byte[] bArr) {
        xaf.b(0, i, bArr.length);
        xge xgeVar = this.a;
        int i2 = xgeVar.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(xgeVar.e * ocf.a(i, i2));
        try {
            a(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            i27.c(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof uhe) {
            uhe uheVar = (uhe) obj;
            if (this.a.equals(uheVar.a) && Objects.equals(this.b, uheVar.b)) {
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
        xge xgeVar = this.a;
        sb.append(xgeVar);
        if (8 % xgeVar.d != 0) {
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

    public uhe(String str, String str2) {
        this(new xge(str, str2.toCharArray()), (Character) '=');
    }
}
