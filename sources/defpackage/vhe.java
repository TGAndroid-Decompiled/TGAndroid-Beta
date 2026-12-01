package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.math.RoundingMode;
public class vhe {
    public static final ehe d;
    public final yge a;
    public final Character b;
    public volatile vhe c;

    static {
        new khe("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new khe("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new vhe("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new vhe("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new ehe(new yge("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public vhe(yge ygeVar, Character ch) {
        this.a = ygeVar;
        if (ch != null) {
            byte[] bArr = ygeVar.g;
            if (bArr.length > 61 && bArr[61] != -1) {
                te6.i(abf.a("Padding character %s was already in alphabet", ch));
                throw null;
            }
        }
        this.b = ch;
    }

    public void a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        yaf.b(0, i, bArr.length);
        while (i2 < i) {
            yge ygeVar = this.a;
            b(i2, Math.min(ygeVar.f, i - i2), sb, bArr);
            i2 += ygeVar.f;
        }
    }

    public final void b(int i, int i2, StringBuilder sb, byte[] bArr) {
        yaf.b(i, i + i2, bArr.length);
        yge ygeVar = this.a;
        int i3 = ygeVar.f;
        int i4 = ygeVar.d;
        if (i2 <= i3) {
            int i5 = 0;
            long j = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                j = (j | (bArr[i + i6] & 255)) << 8;
            }
            int i7 = (i2 + 1) << 3;
            while (i5 < (i2 << 3)) {
                sb.append(ygeVar.b[((int) (j >>> ((i7 - i4) - i5))) & ygeVar.c]);
                i5 += i4;
            }
            if (this.b != null) {
                while (i5 < (ygeVar.f << 3)) {
                    sb.append('=');
                    i5 += i4;
                }
                return;
            }
            return;
        }
        af8.d();
    }

    public final String c(int i, byte[] bArr) {
        yaf.b(0, i, bArr.length);
        yge ygeVar = this.a;
        int i2 = ygeVar.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(ygeVar.e * pcf.a(i, i2));
        try {
            a(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            h27.c(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vhe) {
            vhe vheVar = (vhe) obj;
            if (this.a.equals(vheVar.a) && Objects.equals(this.b, vheVar.b)) {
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
        yge ygeVar = this.a;
        sb.append(ygeVar);
        if (8 % ygeVar.d != 0) {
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

    public vhe(String str, String str2) {
        this(new yge(str, str2.toCharArray()), (Character) '=');
    }
}
