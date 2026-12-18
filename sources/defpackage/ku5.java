package defpackage;

import java.io.EOFException;
import java.io.InputStream;
public final class ku5 {
    public static final gf4 e = new gf4((byte) 1);
    public final ni9 a;
    public final nu5 b;
    public final lu5 c;
    public final kn4 d;

    public ku5(InputStream inputStream, long j, int i, nu5 nu5Var, lu5 lu5Var) {
        ni9 ni9Var = new ni9(inputStream, j, i);
        this.a = ni9Var;
        this.d = new kn4(ni9Var);
        this.b = nu5Var;
        this.c = lu5Var;
    }

    public static String a(byte[] bArr, int i, hu5 hu5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (hu5Var != hu5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = hu5Var.b;
                    if (i2 == b) {
                        i = (i3 + 1) - b;
                        break;
                    }
                } else {
                    i2 = 0;
                }
            }
        }
        try {
            String str = new String(bArr, 0, i, hu5Var.a.name());
            if (str.length() > 0 && str.charAt(0) == 65279) {
                return str.substring(1);
            }
            return str;
        } catch (Exception unused) {
            return "";
        }
    }

    public final hu5 b() {
        byte B = this.d.B();
        if (B != 0) {
            if (B != 1) {
                if (B != 2) {
                    if (B == 3) {
                        return hu5.UTF_8;
                    }
                    throw new Exception(le9.l(B, "Invalid encoding: "));
                }
                return hu5.UTF_16BE;
            }
            return hu5.UTF_16;
        }
        return hu5.ISO_8859_1;
    }

    public final String c(int i, hu5 hu5Var) {
        if (i <= this.a.e()) {
            ju5 ju5Var = (ju5) e.get();
            byte[] bArr = ju5Var.a;
            if (i > bArr.length) {
                int length = bArr.length << 1;
                while (i > length) {
                    length <<= 1;
                }
                bArr = new byte[length];
                ju5Var.a = bArr;
            }
            int i2 = 0;
            while (i2 < i) {
                int read = ((l71) this.d.a).read(bArr, i2, i - i2);
                if (read > 0) {
                    i2 += read;
                } else {
                    throw new EOFException();
                }
            }
            return a(bArr, i, hu5Var, true);
        }
        throw new Exception(le9.l(i, "Could not read fixed-length string of length: "));
    }

    public final String d(int i, hu5 hu5Var) {
        int min = Math.min(i, (int) this.a.e());
        ju5 ju5Var = (ju5) e.get();
        byte[] bArr = ju5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            ju5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte B = this.d.B();
            bArr[i3] = B;
            if (B == 0 && (hu5Var != hu5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                i2++;
                byte b = hu5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, hu5Var, false);
                }
            } else {
                i2 = 0;
            }
        }
        throw new Exception("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        ni9 ni9Var = this.a;
        sb.append(ni9Var.b);
        sb.append(", ");
        sb.append(ni9Var.e());
        sb.append(" left]");
        return sb.toString();
    }
}
