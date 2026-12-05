package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.math.RoundingMode;
public class ike {
    public static final rje d;
    public final lje a;
    public final Character b;
    public volatile ike c;

    static {
        new xje("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new xje("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new ike("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new ike("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new rje(new lje("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public ike(lje ljeVar, Character ch) {
        this.a = ljeVar;
        if (ch != null) {
            byte[] bArr = ljeVar.g;
            if (bArr.length > 61 && bArr[61] != -1) {
                zf6.i(qdf.a("Padding character %s was already in alphabet", ch));
                throw null;
            }
        }
        this.b = ch;
    }

    public void a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        pdf.b(0, i, bArr.length);
        while (i2 < i) {
            lje ljeVar = this.a;
            b(i2, Math.min(ljeVar.f, i - i2), sb, bArr);
            i2 += ljeVar.f;
        }
    }

    public final void b(int i, int i2, StringBuilder sb, byte[] bArr) {
        pdf.b(i, i + i2, bArr.length);
        lje ljeVar = this.a;
        int i3 = ljeVar.f;
        int i4 = ljeVar.d;
        if (i2 <= i3) {
            int i5 = 0;
            long j = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                j = (j | (bArr[i + i6] & 255)) << 8;
            }
            int i7 = (i2 + 1) << 3;
            while (i5 < (i2 << 3)) {
                sb.append(ljeVar.b[((int) (j >>> ((i7 - i4) - i5))) & ljeVar.c]);
                i5 += i4;
            }
            if (this.b != null) {
                while (i5 < (ljeVar.f << 3)) {
                    sb.append('=');
                    i5 += i4;
                }
                return;
            }
            return;
        }
        ab8.i();
    }

    public final String c(int i, byte[] bArr) {
        pdf.b(0, i, bArr.length);
        lje ljeVar = this.a;
        int i2 = ljeVar.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(ljeVar.e * hff.a(i, i2));
        try {
            a(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            m37.b(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ike) {
            ike ikeVar = (ike) obj;
            if (this.a.equals(ikeVar.a) && Objects.equals(this.b, ikeVar.b)) {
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
        lje ljeVar = this.a;
        sb.append(ljeVar);
        if (8 % ljeVar.d != 0) {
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

    public ike(String str, String str2) {
        this(new lje(str, str2.toCharArray()), (Character) '=');
    }
}
