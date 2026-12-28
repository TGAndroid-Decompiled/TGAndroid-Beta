package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.math.RoundingMode;
public class o9h {
    public static final x8h d;
    public final r8h a;
    public final Character b;
    public volatile o9h c;

    static {
        new d9h("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new d9h("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new o9h("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new o9h("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new x8h(new r8h("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public o9h(r8h r8hVar, Character ch) {
        this.a = r8hVar;
        if (ch != null) {
            byte[] bArr = r8hVar.g;
            if (bArr.length > 61 && bArr[61] != -1) {
                ji6.l(z3i.a("Padding character %s was already in alphabet", ch));
                throw null;
            }
        }
        this.b = ch;
    }

    public void a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        y3i.b(0, i, bArr.length);
        while (i2 < i) {
            r8h r8hVar = this.a;
            b(i2, Math.min(r8hVar.f, i - i2), sb, bArr);
            i2 += r8hVar.f;
        }
    }

    public final void b(int i, int i2, StringBuilder sb, byte[] bArr) {
        y3i.b(i, i + i2, bArr.length);
        r8h r8hVar = this.a;
        int i3 = r8hVar.f;
        int i4 = r8hVar.d;
        if (i2 <= i3) {
            int i5 = 0;
            long j = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                j = (j | (bArr[i + i6] & 255)) << 8;
            }
            int i7 = (i2 + 1) << 3;
            while (i5 < (i2 << 3)) {
                sb.append(r8hVar.b[((int) (j >>> ((i7 - i4) - i5))) & r8hVar.c]);
                i5 += i4;
            }
            if (this.b != null) {
                while (i5 < (r8hVar.f << 3)) {
                    sb.append('=');
                    i5 += i4;
                }
                return;
            }
            return;
        }
        q78.d();
    }

    public final String c(int i, byte[] bArr) {
        y3i.b(0, i, bArr.length);
        r8h r8hVar = this.a;
        int i2 = r8hVar.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(r8hVar.e * n7i.a(i, i2));
        try {
            a(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            yl7.j(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o9h) {
            o9h o9hVar = (o9h) obj;
            if (this.a.equals(o9hVar.a) && Objects.equals(this.b, o9hVar.b)) {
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
        r8h r8hVar = this.a;
        sb.append(r8hVar);
        if (8 % r8hVar.d != 0) {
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

    public o9h(String str, String str2) {
        this(new r8h(str, str2.toCharArray()), (Character) '=');
    }
}
