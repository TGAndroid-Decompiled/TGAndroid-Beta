package defpackage;

import java.io.EOFException;
import java.io.InputStream;
public final class cn5 {
    public static final wa4 e = new wa4((byte) 1);
    public final w79 a;
    public final fn5 b;
    public final dn5 c;
    public final gj4 d;

    public cn5(InputStream inputStream, long j, int i, fn5 fn5Var, dn5 dn5Var) {
        w79 w79Var = new w79(inputStream, j, i);
        this.a = w79Var;
        this.d = new gj4(w79Var, (byte) 8);
        this.b = fn5Var;
        this.c = dn5Var;
    }

    public static String a(byte[] bArr, int i, zm5 zm5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (zm5Var != zm5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = zm5Var.b;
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
            String str = new String(bArr, 0, i, zm5Var.a.name());
            if (str.length() > 0 && str.charAt(0) == 65279) {
                return str.substring(1);
            }
            return str;
        } catch (Exception unused) {
            return "";
        }
    }

    public final zm5 b() {
        byte a0 = this.d.a0();
        if (a0 != 0) {
            if (a0 != 1) {
                if (a0 != 2) {
                    if (a0 == 3) {
                        return zm5.UTF_8;
                    }
                    throw new Exception(ep9.j(a0, "Invalid encoding: "));
                }
                return zm5.UTF_16BE;
            }
            return zm5.UTF_16;
        }
        return zm5.ISO_8859_1;
    }

    public final String c(int i, zm5 zm5Var) {
        if (i <= this.a.e()) {
            bn5 bn5Var = (bn5) e.get();
            byte[] bArr = bn5Var.a;
            if (i > bArr.length) {
                int length = bArr.length << 1;
                while (i > length) {
                    length <<= 1;
                }
                bArr = new byte[length];
                bn5Var.a = bArr;
            }
            int i2 = 0;
            while (i2 < i) {
                int read = ((h61) this.d.b).read(bArr, i2, i - i2);
                if (read > 0) {
                    i2 += read;
                } else {
                    throw new EOFException();
                }
            }
            return a(bArr, i, zm5Var, true);
        }
        throw new Exception(ep9.j(i, "Could not read fixed-length string of length: "));
    }

    public final String d(int i, zm5 zm5Var) {
        int min = Math.min(i, (int) this.a.e());
        bn5 bn5Var = (bn5) e.get();
        byte[] bArr = bn5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            bn5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte a0 = this.d.a0();
            bArr[i3] = a0;
            if (a0 == 0 && (zm5Var != zm5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                i2++;
                byte b = zm5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, zm5Var, false);
                }
            } else {
                i2 = 0;
            }
        }
        throw new Exception("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        w79 w79Var = this.a;
        sb.append(w79Var.b);
        sb.append(", ");
        sb.append(w79Var.e());
        sb.append(" left]");
        return sb.toString();
    }
}
