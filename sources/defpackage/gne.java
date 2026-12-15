package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.math.RoundingMode;
public class gne {
    public static final pme d;
    public final jme a;
    public final Character b;
    public volatile gne c;

    static {
        new vme("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new vme("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new gne("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new gne("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new pme(new jme("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public gne(jme jmeVar, Character ch) {
        this.a = jmeVar;
        if (ch != null) {
            byte[] bArr = jmeVar.g;
            if (bArr.length > 61 && bArr[61] != -1) {
                ji6.j(pgf.a("Padding character %s was already in alphabet", ch));
                throw null;
            }
        }
        this.b = ch;
    }

    public void a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        ogf.b(0, i, bArr.length);
        while (i2 < i) {
            jme jmeVar = this.a;
            b(i2, Math.min(jmeVar.f, i - i2), sb, bArr);
            i2 += jmeVar.f;
        }
    }

    public final void b(int i, int i2, StringBuilder sb, byte[] bArr) {
        ogf.b(i, i + i2, bArr.length);
        jme jmeVar = this.a;
        int i3 = jmeVar.f;
        int i4 = jmeVar.d;
        if (i2 <= i3) {
            int i5 = 0;
            long j = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                j = (j | (bArr[i + i6] & 255)) << 8;
            }
            int i7 = (i2 + 1) << 3;
            while (i5 < (i2 << 3)) {
                sb.append(jmeVar.b[((int) (j >>> ((i7 - i4) - i5))) & jmeVar.c]);
                i5 += i4;
            }
            if (this.b != null) {
                while (i5 < (jmeVar.f << 3)) {
                    sb.append('=');
                    i5 += i4;
                }
                return;
            }
            return;
        }
        ld8.h();
    }

    public final String c(int i, byte[] bArr) {
        ogf.b(0, i, bArr.length);
        jme jmeVar = this.a;
        int i2 = jmeVar.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(jmeVar.e * gif.a(i, i2));
        try {
            a(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            l57.a(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gne) {
            gne gneVar = (gne) obj;
            if (this.a.equals(gneVar.a) && Objects.equals(this.b, gneVar.b)) {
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
        jme jmeVar = this.a;
        sb.append(jmeVar);
        if (8 % jmeVar.d != 0) {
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

    public gne(String str, String str2) {
        this(new jme(str, str2.toCharArray()), (Character) '=');
    }
}
