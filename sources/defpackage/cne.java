package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.math.RoundingMode;
public class cne {
    public static final lme d;
    public final fme a;
    public final Character b;
    public volatile cne c;

    static {
        new rme("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new rme("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new cne("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new cne("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new lme(new fme("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public cne(fme fmeVar, Character ch) {
        this.a = fmeVar;
        if (ch != null) {
            byte[] bArr = fmeVar.g;
            if (bArr.length > 61 && bArr[61] != -1) {
                gi6.j(lgf.a("Padding character %s was already in alphabet", ch));
                throw null;
            }
        }
        this.b = ch;
    }

    public void a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        kgf.b(0, i, bArr.length);
        while (i2 < i) {
            fme fmeVar = this.a;
            b(i2, Math.min(fmeVar.f, i - i2), sb, bArr);
            i2 += fmeVar.f;
        }
    }

    public final void b(int i, int i2, StringBuilder sb, byte[] bArr) {
        kgf.b(i, i + i2, bArr.length);
        fme fmeVar = this.a;
        int i3 = fmeVar.f;
        int i4 = fmeVar.d;
        if (i2 <= i3) {
            int i5 = 0;
            long j = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                j = (j | (bArr[i + i6] & 255)) << 8;
            }
            int i7 = (i2 + 1) << 3;
            while (i5 < (i2 << 3)) {
                sb.append(fmeVar.b[((int) (j >>> ((i7 - i4) - i5))) & fmeVar.c]);
                i5 += i4;
            }
            if (this.b != null) {
                while (i5 < (fmeVar.f << 3)) {
                    sb.append('=');
                    i5 += i4;
                }
                return;
            }
            return;
        }
        id8.h();
    }

    public final String c(int i, byte[] bArr) {
        kgf.b(0, i, bArr.length);
        fme fmeVar = this.a;
        int i2 = fmeVar.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(fmeVar.e * cif.a(i, i2));
        try {
            a(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            i57.a(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cne) {
            cne cneVar = (cne) obj;
            if (this.a.equals(cneVar.a) && Objects.equals(this.b, cneVar.b)) {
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
        fme fmeVar = this.a;
        sb.append(fmeVar);
        if (8 % fmeVar.d != 0) {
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

    public cne(String str, String str2) {
        this(new fme(str, str2.toCharArray()), (Character) '=');
    }
}
