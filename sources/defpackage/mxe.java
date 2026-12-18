package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.math.RoundingMode;
public class mxe {
    public static final vwe d;
    public final pwe a;
    public final Character b;
    public volatile mxe c;

    static {
        new bxe("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new bxe("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new mxe("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new mxe("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new vwe(new pwe("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public mxe(pwe pweVar, Character ch) {
        this.a = pweVar;
        if (ch != null) {
            byte[] bArr = pweVar.g;
            if (bArr.length > 61 && bArr[61] != -1) {
                nn6.k(jrf.a("Padding character %s was already in alphabet", ch));
                throw null;
            }
        }
        this.b = ch;
    }

    public void a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        irf.b(0, i, bArr.length);
        while (i2 < i) {
            pwe pweVar = this.a;
            b(i2, Math.min(pweVar.f, i - i2), sb, bArr);
            i2 += pweVar.f;
        }
    }

    public final void b(int i, int i2, StringBuilder sb, byte[] bArr) {
        irf.b(i, i + i2, bArr.length);
        pwe pweVar = this.a;
        int i3 = pweVar.f;
        int i4 = pweVar.d;
        if (i2 <= i3) {
            int i5 = 0;
            long j = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                j = (j | (bArr[i + i6] & 255)) << 8;
            }
            int i7 = (i2 + 1) << 3;
            while (i5 < (i2 << 3)) {
                sb.append(pweVar.b[((int) (j >>> ((i7 - i4) - i5))) & pweVar.c]);
                i5 += i4;
            }
            if (this.b != null) {
                while (i5 < (pweVar.f << 3)) {
                    sb.append('=');
                    i5 += i4;
                }
                return;
            }
            return;
        }
        ce8.d();
    }

    public final String c(int i, byte[] bArr) {
        irf.b(0, i, bArr.length);
        pwe pweVar = this.a;
        int i2 = pweVar.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(pweVar.e * ktf.a(i, i2));
        try {
            a(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            tr7.i(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof mxe) {
            mxe mxeVar = (mxe) obj;
            if (this.a.equals(mxeVar.a) && Objects.equals(this.b, mxeVar.b)) {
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
        pwe pweVar = this.a;
        sb.append(pweVar);
        if (8 % pweVar.d != 0) {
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

    public mxe(String str, String str2) {
        this(new pwe(str, str2.toCharArray()), (Character) '=');
    }
}
