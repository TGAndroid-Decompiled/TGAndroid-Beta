package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.math.RoundingMode;
public class ene {
    public static final nme d;
    public final hme a;
    public final Character b;
    public volatile ene c;

    static {
        new tme("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new tme("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new ene("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new ene("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new nme(new hme("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public ene(hme hmeVar, Character ch) {
        this.a = hmeVar;
        if (ch != null) {
            byte[] bArr = hmeVar.g;
            if (bArr.length > 61 && bArr[61] != -1) {
                hi6.j(ngf.a("Padding character %s was already in alphabet", ch));
                throw null;
            }
        }
        this.b = ch;
    }

    public void a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        mgf.b(0, i, bArr.length);
        while (i2 < i) {
            hme hmeVar = this.a;
            b(i2, Math.min(hmeVar.f, i - i2), sb, bArr);
            i2 += hmeVar.f;
        }
    }

    public final void b(int i, int i2, StringBuilder sb, byte[] bArr) {
        mgf.b(i, i + i2, bArr.length);
        hme hmeVar = this.a;
        int i3 = hmeVar.f;
        int i4 = hmeVar.d;
        if (i2 <= i3) {
            int i5 = 0;
            long j = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                j = (j | (bArr[i + i6] & 255)) << 8;
            }
            int i7 = (i2 + 1) << 3;
            while (i5 < (i2 << 3)) {
                sb.append(hmeVar.b[((int) (j >>> ((i7 - i4) - i5))) & hmeVar.c]);
                i5 += i4;
            }
            if (this.b != null) {
                while (i5 < (hmeVar.f << 3)) {
                    sb.append('=');
                    i5 += i4;
                }
                return;
            }
            return;
        }
        jd8.h();
    }

    public final String c(int i, byte[] bArr) {
        mgf.b(0, i, bArr.length);
        hme hmeVar = this.a;
        int i2 = hmeVar.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(hmeVar.e * eif.a(i, i2));
        try {
            a(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            j57.a(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ene) {
            ene eneVar = (ene) obj;
            if (this.a.equals(eneVar.a) && Objects.equals(this.b, eneVar.b)) {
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
        hme hmeVar = this.a;
        sb.append(hmeVar);
        if (8 % hmeVar.d != 0) {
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

    public ene(String str, String str2) {
        this(new hme(str, str2.toCharArray()), (Character) '=');
    }
}
