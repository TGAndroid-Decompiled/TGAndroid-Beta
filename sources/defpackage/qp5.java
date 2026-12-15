package defpackage;

import java.io.EOFException;
import java.io.InputStream;
public final class qp5 {
    public static final tb4 e = new tb4((byte) 1);
    public final pb9 a;
    public final tp5 b;
    public final rp5 c;
    public final yl4 d;

    public qp5(InputStream inputStream, long j, int i, tp5 tp5Var, rp5 rp5Var) {
        pb9 pb9Var = new pb9(inputStream, j, i);
        this.a = pb9Var;
        this.d = new yl4(pb9Var, (byte) 9);
        this.b = tp5Var;
        this.c = rp5Var;
    }

    public static String a(byte[] bArr, int i, np5 np5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (np5Var != np5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = np5Var.b;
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
            String str = new String(bArr, 0, i, np5Var.a.name());
            if (str.length() > 0 && str.charAt(0) == 65279) {
                return str.substring(1);
            }
            return str;
        } catch (Exception unused) {
            return "";
        }
    }

    public final np5 b() {
        byte G = this.d.G();
        if (G != 0) {
            if (G != 1) {
                if (G != 2) {
                    if (G == 3) {
                        return np5.UTF_8;
                    }
                    throw new Exception(qs9.j(G, "Invalid encoding: "));
                }
                return np5.UTF_16BE;
            }
            return np5.UTF_16;
        }
        return np5.ISO_8859_1;
    }

    public final String c(int i, np5 np5Var) {
        if (i <= this.a.e()) {
            pp5 pp5Var = (pp5) e.get();
            byte[] bArr = pp5Var.a;
            if (i > bArr.length) {
                int length = bArr.length << 1;
                while (i > length) {
                    length <<= 1;
                }
                bArr = new byte[length];
                pp5Var.a = bArr;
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
            return a(bArr, i, np5Var, true);
        }
        throw new Exception(qs9.j(i, "Could not read fixed-length string of length: "));
    }

    public final String d(int i, np5 np5Var) {
        int min = Math.min(i, (int) this.a.e());
        pp5 pp5Var = (pp5) e.get();
        byte[] bArr = pp5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            pp5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte G = this.d.G();
            bArr[i3] = G;
            if (G == 0 && (np5Var != np5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                i2++;
                byte b = np5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, np5Var, false);
                }
            } else {
                i2 = 0;
            }
        }
        throw new Exception("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        pb9 pb9Var = this.a;
        sb.append(pb9Var.b);
        sb.append(", ");
        sb.append(pb9Var.e());
        sb.append(" left]");
        return sb.toString();
    }
}
