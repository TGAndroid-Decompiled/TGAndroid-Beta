package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.math.RoundingMode;
public class a0f {
    public static final jze d;
    public final dze a;
    public final Character b;
    public volatile a0f c;

    static {
        new pze("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new pze("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new a0f("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new a0f("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new jze(new dze("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public a0f(dze dzeVar, Character ch) {
        this.a = dzeVar;
        if (ch != null) {
            byte[] bArr = dzeVar.g;
            if (bArr.length > 61 && bArr[61] != -1) {
                wo6.j(wtf.a("Padding character %s was already in alphabet", ch));
                throw null;
            }
        }
        this.b = ch;
    }

    public void a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        vtf.b(0, i, bArr.length);
        while (i2 < i) {
            dze dzeVar = this.a;
            b(i2, Math.min(dzeVar.f, i - i2), sb, bArr);
            i2 += dzeVar.f;
        }
    }

    public final void b(int i, int i2, StringBuilder sb, byte[] bArr) {
        vtf.b(i, i + i2, bArr.length);
        dze dzeVar = this.a;
        int i3 = dzeVar.f;
        int i4 = dzeVar.d;
        if (i2 <= i3) {
            int i5 = 0;
            long j = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                j = (j | (bArr[i + i6] & 255)) << 8;
            }
            int i7 = (i2 + 1) << 3;
            while (i5 < (i2 << 3)) {
                sb.append(dzeVar.b[((int) (j >>> ((i7 - i4) - i5))) & dzeVar.c]);
                i5 += i4;
            }
            if (this.b != null) {
                while (i5 < (dzeVar.f << 3)) {
                    sb.append('=');
                    i5 += i4;
                }
                return;
            }
            return;
        }
        qf8.d();
    }

    public final String c(int i, byte[] bArr) {
        vtf.b(0, i, bArr.length);
        dze dzeVar = this.a;
        int i2 = dzeVar.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(dzeVar.e * xvf.a(i, i2));
        try {
            a(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            ft7.h(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a0f) {
            a0f a0fVar = (a0f) obj;
            if (this.a.equals(a0fVar.a) && Objects.equals(this.b, a0fVar.b)) {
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
        dze dzeVar = this.a;
        sb.append(dzeVar);
        if (8 % dzeVar.d != 0) {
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

    public a0f(String str, String str2) {
        this(new dze(str, str2.toCharArray()), (Character) '=');
    }
}
