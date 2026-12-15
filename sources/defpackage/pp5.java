package defpackage;

import java.io.EOFException;
import java.io.InputStream;
public final class pp5 {
    public static final sb4 e = new sb4((byte) 1);
    public final ob9 a;
    public final sp5 b;
    public final qp5 c;
    public final xl4 d;

    public pp5(InputStream inputStream, long j, int i, sp5 sp5Var, qp5 qp5Var) {
        ob9 ob9Var = new ob9(inputStream, j, i);
        this.a = ob9Var;
        this.d = new xl4(ob9Var, (byte) 9);
        this.b = sp5Var;
        this.c = qp5Var;
    }

    public static String a(byte[] bArr, int i, mp5 mp5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (mp5Var != mp5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = mp5Var.b;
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
            String str = new String(bArr, 0, i, mp5Var.a.name());
            if (str.length() > 0 && str.charAt(0) == 65279) {
                return str.substring(1);
            }
            return str;
        } catch (Exception unused) {
            return "";
        }
    }

    public final mp5 b() {
        byte G = this.d.G();
        if (G != 0) {
            if (G != 1) {
                if (G != 2) {
                    if (G == 3) {
                        return mp5.UTF_8;
                    }
                    throw new Exception(ps9.j(G, "Invalid encoding: "));
                }
                return mp5.UTF_16BE;
            }
            return mp5.UTF_16;
        }
        return mp5.ISO_8859_1;
    }

    public final String c(int i, mp5 mp5Var) {
        if (i <= this.a.e()) {
            op5 op5Var = (op5) e.get();
            byte[] bArr = op5Var.a;
            if (i > bArr.length) {
                int length = bArr.length << 1;
                while (i > length) {
                    length <<= 1;
                }
                bArr = new byte[length];
                op5Var.a = bArr;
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
            return a(bArr, i, mp5Var, true);
        }
        throw new Exception(ps9.j(i, "Could not read fixed-length string of length: "));
    }

    public final String d(int i, mp5 mp5Var) {
        int min = Math.min(i, (int) this.a.e());
        op5 op5Var = (op5) e.get();
        byte[] bArr = op5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            op5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte G = this.d.G();
            bArr[i3] = G;
            if (G == 0 && (mp5Var != mp5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                i2++;
                byte b = mp5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, mp5Var, false);
                }
            } else {
                i2 = 0;
            }
        }
        throw new Exception("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        ob9 ob9Var = this.a;
        sb.append(ob9Var.b);
        sb.append(", ");
        sb.append(ob9Var.e());
        sb.append(" left]");
        return sb.toString();
    }
}
