package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.math.RoundingMode;
public class oqe {
    public static final xpe d;
    public final rpe a;
    public final Character b;
    public volatile oqe c;

    static {
        new dqe("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new dqe("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new oqe("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new oqe("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new xpe(new rpe("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public oqe(rpe rpeVar, Character ch) {
        this.a = rpeVar;
        if (ch != null) {
            byte[] bArr = rpeVar.g;
            if (bArr.length > 61 && bArr[61] != -1) {
                vi6.i(vjf.a("Padding character %s was already in alphabet", ch));
                throw null;
            }
        }
        this.b = ch;
    }

    public void a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        ujf.b(0, i, bArr.length);
        while (i2 < i) {
            rpe rpeVar = this.a;
            b(i2, Math.min(rpeVar.f, i - i2), sb, bArr);
            i2 += rpeVar.f;
        }
    }

    public final void b(int i, int i2, StringBuilder sb, byte[] bArr) {
        ujf.b(i, i + i2, bArr.length);
        rpe rpeVar = this.a;
        int i3 = rpeVar.f;
        int i4 = rpeVar.d;
        if (i2 <= i3) {
            int i5 = 0;
            long j = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                j = (j | (bArr[i + i6] & 255)) << 8;
            }
            int i7 = (i2 + 1) << 3;
            while (i5 < (i2 << 3)) {
                sb.append(rpeVar.b[((int) (j >>> ((i7 - i4) - i5))) & rpeVar.c]);
                i5 += i4;
            }
            if (this.b != null) {
                while (i5 < (rpeVar.f << 3)) {
                    sb.append('=');
                    i5 += i4;
                }
                return;
            }
            return;
        }
        ze8.h();
    }

    public final String c(int i, byte[] bArr) {
        ujf.b(0, i, bArr.length);
        rpe rpeVar = this.a;
        int i2 = rpeVar.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(rpeVar.e * mlf.a(i, i2));
        try {
            a(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            o67.b(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof oqe) {
            oqe oqeVar = (oqe) obj;
            if (this.a.equals(oqeVar.a) && Objects.equals(this.b, oqeVar.b)) {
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
        rpe rpeVar = this.a;
        sb.append(rpeVar);
        if (8 % rpeVar.d != 0) {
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

    public oqe(String str, String str2) {
        this(new rpe(str, str2.toCharArray()), (Character) '=');
    }
}
