package defpackage;

import java.io.EOFException;
import java.io.InputStream;
public final class np5 {
    public static final qb4 e = new qb4((byte) 1);
    public final lb9 a;
    public final qp5 b;
    public final op5 c;
    public final vl4 d;

    public np5(InputStream inputStream, long j, int i, qp5 qp5Var, op5 op5Var) {
        lb9 lb9Var = new lb9(inputStream, j, i);
        this.a = lb9Var;
        this.d = new vl4(lb9Var, (byte) 9);
        this.b = qp5Var;
        this.c = op5Var;
    }

    public static String a(byte[] bArr, int i, kp5 kp5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (kp5Var != kp5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = kp5Var.b;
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
            String str = new String(bArr, 0, i, kp5Var.a.name());
            if (str.length() > 0 && str.charAt(0) == 65279) {
                return str.substring(1);
            }
            return str;
        } catch (Exception unused) {
            return "";
        }
    }

    public final kp5 b() {
        byte G = this.d.G();
        if (G != 0) {
            if (G != 1) {
                if (G != 2) {
                    if (G == 3) {
                        return kp5.UTF_8;
                    }
                    throw new Exception(ms9.j(G, "Invalid encoding: "));
                }
                return kp5.UTF_16BE;
            }
            return kp5.UTF_16;
        }
        return kp5.ISO_8859_1;
    }

    public final String c(int i, kp5 kp5Var) {
        if (i <= this.a.e()) {
            mp5 mp5Var = (mp5) e.get();
            byte[] bArr = mp5Var.a;
            if (i > bArr.length) {
                int length = bArr.length << 1;
                while (i > length) {
                    length <<= 1;
                }
                bArr = new byte[length];
                mp5Var.a = bArr;
            }
            int i2 = 0;
            while (i2 < i) {
                int read = ((u61) this.d.b).read(bArr, i2, i - i2);
                if (read > 0) {
                    i2 += read;
                } else {
                    throw new EOFException();
                }
            }
            return a(bArr, i, kp5Var, true);
        }
        throw new Exception(ms9.j(i, "Could not read fixed-length string of length: "));
    }

    public final String d(int i, kp5 kp5Var) {
        int min = Math.min(i, (int) this.a.e());
        mp5 mp5Var = (mp5) e.get();
        byte[] bArr = mp5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            mp5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte G = this.d.G();
            bArr[i3] = G;
            if (G == 0 && (kp5Var != kp5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                i2++;
                byte b = kp5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, kp5Var, false);
                }
            } else {
                i2 = 0;
            }
        }
        throw new Exception("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        lb9 lb9Var = this.a;
        sb.append(lb9Var.b);
        sb.append(", ");
        sb.append(lb9Var.e());
        sb.append(" left]");
        return sb.toString();
    }
}
