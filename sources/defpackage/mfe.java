package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.math.RoundingMode;
public class mfe {
    public static final uee d;
    public final oee a;
    public final Character b;
    public volatile mfe c;

    static {
        new bfe("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new bfe("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new mfe("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new mfe("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new uee(new oee("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public mfe(oee oeeVar, Character ch) {
        this.a = oeeVar;
        if (ch != null) {
            byte[] bArr = oeeVar.g;
            if (bArr.length > 61 && bArr[61] != -1) {
                no5.i(n8f.a("Padding character %s was already in alphabet", ch));
                throw null;
            }
        }
        this.b = ch;
    }

    public void a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        m8f.b(0, i, bArr.length);
        while (i2 < i) {
            oee oeeVar = this.a;
            b(i2, Math.min(oeeVar.f, i - i2), sb, bArr);
            i2 += oeeVar.f;
        }
    }

    public final void b(int i, int i2, StringBuilder sb, byte[] bArr) {
        m8f.b(i, i + i2, bArr.length);
        oee oeeVar = this.a;
        int i3 = oeeVar.f;
        int i4 = oeeVar.d;
        if (i2 <= i3) {
            int i5 = 0;
            long j = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                j = (j | (bArr[i + i6] & 255)) << 8;
            }
            int i7 = (i2 + 1) << 3;
            while (i5 < (i2 << 3)) {
                sb.append(oeeVar.b[((int) (j >>> ((i7 - i4) - i5))) & oeeVar.c]);
                i5 += i4;
            }
            if (this.b != null) {
                while (i5 < (oeeVar.f << 3)) {
                    sb.append('=');
                    i5 += i4;
                }
                return;
            }
            return;
        }
        vr8.c();
    }

    public final String c(int i, byte[] bArr) {
        m8f.b(0, i, bArr.length);
        oee oeeVar = this.a;
        int i2 = oeeVar.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(oeeVar.e * daf.a(i, i2));
        try {
            a(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            c17.c(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof mfe) {
            mfe mfeVar = (mfe) obj;
            if (this.a.equals(mfeVar.a) && Objects.equals(this.b, mfeVar.b)) {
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
        oee oeeVar = this.a;
        sb.append(oeeVar);
        if (8 % oeeVar.d != 0) {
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

    public mfe(String str, String str2) {
        this(new oee(str, str2.toCharArray()), (Character) '=');
    }
}
