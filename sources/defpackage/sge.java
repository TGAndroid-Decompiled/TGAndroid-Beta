package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.math.RoundingMode;
public class sge {
    public static final age d;
    public final ufe a;
    public final Character b;
    public volatile sge c;

    static {
        new hge("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new hge("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new sge("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new sge("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new age(new ufe("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public sge(ufe ufeVar, Character ch) {
        this.a = ufeVar;
        if (ch != null) {
            byte[] bArr = ufeVar.g;
            if (bArr.length > 61 && bArr[61] != -1) {
                wd6.i(v9f.a("Padding character %s was already in alphabet", ch));
                throw null;
            }
        }
        this.b = ch;
    }

    public void a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        t9f.b(0, i, bArr.length);
        while (i2 < i) {
            ufe ufeVar = this.a;
            b(i2, Math.min(ufeVar.f, i - i2), sb, bArr);
            i2 += ufeVar.f;
        }
    }

    public final void b(int i, int i2, StringBuilder sb, byte[] bArr) {
        t9f.b(i, i + i2, bArr.length);
        ufe ufeVar = this.a;
        int i3 = ufeVar.f;
        int i4 = ufeVar.d;
        if (i2 <= i3) {
            int i5 = 0;
            long j = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                j = (j | (bArr[i + i6] & 255)) << 8;
            }
            int i7 = (i2 + 1) << 3;
            while (i5 < (i2 << 3)) {
                sb.append(ufeVar.b[((int) (j >>> ((i7 - i4) - i5))) & ufeVar.c]);
                i5 += i4;
            }
            if (this.b != null) {
                while (i5 < (ufeVar.f << 3)) {
                    sb.append('=');
                    i5 += i4;
                }
                return;
            }
            return;
        }
        vd8.d();
    }

    public final String c(int i, byte[] bArr) {
        t9f.b(0, i, bArr.length);
        ufe ufeVar = this.a;
        int i2 = ufeVar.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(ufeVar.e * lbf.a(i, i2));
        try {
            a(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            j17.c(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sge) {
            sge sgeVar = (sge) obj;
            if (this.a.equals(sgeVar.a) && Objects.equals(this.b, sgeVar.b)) {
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
        ufe ufeVar = this.a;
        sb.append(ufeVar);
        if (8 % ufeVar.d != 0) {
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

    public sge(String str, String str2) {
        this(new ufe(str, str2.toCharArray()), (Character) '=');
    }
}
