package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.math.RoundingMode;
public class oke {
    public static final xje d;
    public final rje a;
    public final Character b;
    public volatile oke c;

    static {
        new dke("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new dke("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new oke("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new oke("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new xje(new rje("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public oke(rje rjeVar, Character ch) {
        this.a = rjeVar;
        if (ch != null) {
            byte[] bArr = rjeVar.g;
            if (bArr.length > 61 && bArr[61] != -1) {
                eg6.i(wdf.a("Padding character %s was already in alphabet", ch));
                throw null;
            }
        }
        this.b = ch;
    }

    public void a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        vdf.b(0, i, bArr.length);
        while (i2 < i) {
            rje rjeVar = this.a;
            b(i2, Math.min(rjeVar.f, i - i2), sb, bArr);
            i2 += rjeVar.f;
        }
    }

    public final void b(int i, int i2, StringBuilder sb, byte[] bArr) {
        vdf.b(i, i + i2, bArr.length);
        rje rjeVar = this.a;
        int i3 = rjeVar.f;
        int i4 = rjeVar.d;
        if (i2 <= i3) {
            int i5 = 0;
            long j = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                j = (j | (bArr[i + i6] & 255)) << 8;
            }
            int i7 = (i2 + 1) << 3;
            while (i5 < (i2 << 3)) {
                sb.append(rjeVar.b[((int) (j >>> ((i7 - i4) - i5))) & rjeVar.c]);
                i5 += i4;
            }
            if (this.b != null) {
                while (i5 < (rjeVar.f << 3)) {
                    sb.append('=');
                    i5 += i4;
                }
                return;
            }
            return;
        }
        hb8.i();
    }

    public final String c(int i, byte[] bArr) {
        vdf.b(0, i, bArr.length);
        rje rjeVar = this.a;
        int i2 = rjeVar.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(rjeVar.e * nff.a(i, i2));
        try {
            a(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            s37.b(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof oke) {
            oke okeVar = (oke) obj;
            if (this.a.equals(okeVar.a) && Objects.equals(this.b, okeVar.b)) {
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
        rje rjeVar = this.a;
        sb.append(rjeVar);
        if (8 % rjeVar.d != 0) {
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

    public oke(String str, String str2) {
        this(new rje(str, str2.toCharArray()), (Character) '=');
    }
}
