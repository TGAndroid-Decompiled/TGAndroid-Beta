package defpackage;

import java.io.EOFException;
import java.io.InputStream;
public final class pm5 {
    public static final na4 e = new na4((byte) 1);
    public final m79 a;
    public final sm5 b;
    public final qm5 c;
    public final bn3 d;

    public pm5(InputStream inputStream, long j, int i, sm5 sm5Var, qm5 qm5Var) {
        m79 m79Var = new m79(inputStream, j, i);
        this.a = m79Var;
        this.d = new bn3(m79Var, (byte) 11);
        this.b = sm5Var;
        this.c = qm5Var;
    }

    public static String a(byte[] bArr, int i, mm5 mm5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (mm5Var != mm5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = mm5Var.b;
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
            String str = new String(bArr, 0, i, mm5Var.a.name());
            if (str.length() > 0 && str.charAt(0) == 65279) {
                return str.substring(1);
            }
            return str;
        } catch (Exception unused) {
            return "";
        }
    }

    public final mm5 b() {
        byte u = this.d.u();
        if (u != 0) {
            if (u != 1) {
                if (u != 2) {
                    if (u == 3) {
                        return mm5.UTF_8;
                    }
                    throw new Exception(loa.k(u, "Invalid encoding: "));
                }
                return mm5.UTF_16BE;
            }
            return mm5.UTF_16;
        }
        return mm5.ISO_8859_1;
    }

    public final String c(int i, mm5 mm5Var) {
        if (i <= this.a.f()) {
            om5 om5Var = (om5) e.get();
            byte[] bArr = om5Var.a;
            if (i > bArr.length) {
                int length = bArr.length << 1;
                while (i > length) {
                    length <<= 1;
                }
                bArr = new byte[length];
                om5Var.a = bArr;
            }
            int i2 = 0;
            while (i2 < i) {
                int read = ((q61) this.d.b).read(bArr, i2, i - i2);
                if (read > 0) {
                    i2 += read;
                } else {
                    throw new EOFException();
                }
            }
            return a(bArr, i, mm5Var, true);
        }
        throw new Exception(loa.k(i, "Could not read fixed-length string of length: "));
    }

    public final String d(int i, mm5 mm5Var) {
        int min = Math.min(i, (int) this.a.f());
        om5 om5Var = (om5) e.get();
        byte[] bArr = om5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            om5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte u = this.d.u();
            bArr[i3] = u;
            if (u == 0 && (mm5Var != mm5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                i2++;
                byte b = mm5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, mm5Var, false);
                }
            } else {
                i2 = 0;
            }
        }
        throw new Exception("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        m79 m79Var = this.a;
        sb.append(m79Var.b);
        sb.append(", ");
        sb.append(m79Var.f());
        sb.append(" left]");
        return sb.toString();
    }
}
