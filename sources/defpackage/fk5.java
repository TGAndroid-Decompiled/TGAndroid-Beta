package defpackage;

import java.io.EOFException;
import java.io.InputStream;
public final class fk5 {
    public static final e94 e = new e94((byte) 1);
    public final u49 a;
    public final ik5 b;
    public final gk5 c;
    public final ui4 d;

    public fk5(InputStream inputStream, long j, int i, ik5 ik5Var, gk5 gk5Var) {
        u49 u49Var = new u49(inputStream, j, i);
        this.a = u49Var;
        this.d = new ui4(u49Var, (byte) 7);
        this.b = ik5Var;
        this.c = gk5Var;
    }

    public static String a(byte[] bArr, int i, ck5 ck5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (ck5Var != ck5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = ck5Var.b;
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
            String str = new String(bArr, 0, i, ck5Var.a.name());
            if (str.length() > 0 && str.charAt(0) == 65279) {
                return str.substring(1);
            }
            return str;
        } catch (Exception unused) {
            return "";
        }
    }

    public final ck5 b() {
        byte J = this.d.J();
        if (J != 0) {
            if (J != 1) {
                if (J != 2) {
                    if (J == 3) {
                        return ck5.UTF_8;
                    }
                    throw new Exception(ck9.k(J, "Invalid encoding: "));
                }
                return ck5.UTF_16BE;
            }
            return ck5.UTF_16;
        }
        return ck5.ISO_8859_1;
    }

    public final String c(int i, ck5 ck5Var) {
        if (i <= this.a.e()) {
            ek5 ek5Var = (ek5) e.get();
            byte[] bArr = ek5Var.a;
            if (i > bArr.length) {
                int length = bArr.length << 1;
                while (i > length) {
                    length <<= 1;
                }
                bArr = new byte[length];
                ek5Var.a = bArr;
            }
            int i2 = 0;
            while (i2 < i) {
                int read = ((j51) this.d.b).read(bArr, i2, i - i2);
                if (read > 0) {
                    i2 += read;
                } else {
                    throw new EOFException();
                }
            }
            return a(bArr, i, ck5Var, true);
        }
        throw new Exception(ck9.k(i, "Could not read fixed-length string of length: "));
    }

    public final String d(int i, ck5 ck5Var) {
        int min = Math.min(i, (int) this.a.e());
        ek5 ek5Var = (ek5) e.get();
        byte[] bArr = ek5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            ek5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte J = this.d.J();
            bArr[i3] = J;
            if (J == 0 && (ck5Var != ck5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                i2++;
                byte b = ck5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, ck5Var, false);
                }
            } else {
                i2 = 0;
            }
        }
        throw new Exception("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        u49 u49Var = this.a;
        sb.append(u49Var.b);
        sb.append(", ");
        sb.append(u49Var.e());
        sb.append(" left]");
        return sb.toString();
    }
}
