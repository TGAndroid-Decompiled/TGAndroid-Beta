package defpackage;

import java.io.EOFException;
import java.io.InputStream;
public final class an5 {
    public static final va4 e = new va4((byte) 1);
    public final v79 a;
    public final dn5 b;
    public final bn5 c;
    public final fj4 d;

    public an5(InputStream inputStream, long j, int i, dn5 dn5Var, bn5 bn5Var) {
        v79 v79Var = new v79(inputStream, j, i);
        this.a = v79Var;
        this.d = new fj4(v79Var, (byte) 8);
        this.b = dn5Var;
        this.c = bn5Var;
    }

    public static String a(byte[] bArr, int i, xm5 xm5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (xm5Var != xm5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = xm5Var.b;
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
            String str = new String(bArr, 0, i, xm5Var.a.name());
            if (str.length() > 0 && str.charAt(0) == 65279) {
                return str.substring(1);
            }
            return str;
        } catch (Exception unused) {
            return "";
        }
    }

    public final xm5 b() {
        byte a0 = this.d.a0();
        if (a0 != 0) {
            if (a0 != 1) {
                if (a0 != 2) {
                    if (a0 == 3) {
                        return xm5.UTF_8;
                    }
                    throw new Exception(cn9.k(a0, "Invalid encoding: "));
                }
                return xm5.UTF_16BE;
            }
            return xm5.UTF_16;
        }
        return xm5.ISO_8859_1;
    }

    public final String c(int i, xm5 xm5Var) {
        if (i <= this.a.e()) {
            zm5 zm5Var = (zm5) e.get();
            byte[] bArr = zm5Var.a;
            if (i > bArr.length) {
                int length = bArr.length << 1;
                while (i > length) {
                    length <<= 1;
                }
                bArr = new byte[length];
                zm5Var.a = bArr;
            }
            int i2 = 0;
            while (i2 < i) {
                int read = ((g61) this.d.b).read(bArr, i2, i - i2);
                if (read > 0) {
                    i2 += read;
                } else {
                    throw new EOFException();
                }
            }
            return a(bArr, i, xm5Var, true);
        }
        throw new Exception(cn9.k(i, "Could not read fixed-length string of length: "));
    }

    public final String d(int i, xm5 xm5Var) {
        int min = Math.min(i, (int) this.a.e());
        zm5 zm5Var = (zm5) e.get();
        byte[] bArr = zm5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            zm5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte a0 = this.d.a0();
            bArr[i3] = a0;
            if (a0 == 0 && (xm5Var != xm5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                i2++;
                byte b = xm5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, xm5Var, false);
                }
            } else {
                i2 = 0;
            }
        }
        throw new Exception("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        v79 v79Var = this.a;
        sb.append(v79Var.b);
        sb.append(", ");
        sb.append(v79Var.e());
        sb.append(" left]");
        return sb.toString();
    }
}
