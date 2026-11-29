package defpackage;

import java.io.EOFException;
import java.io.InputStream;
public final class al5 {
    public static final y94 e = new y94((byte) 1);
    public final b59 a;
    public final dl5 b;
    public final bl5 c;
    public final tk3 d;

    public al5(InputStream inputStream, long j, int i, dl5 dl5Var, bl5 bl5Var) {
        b59 b59Var = new b59(inputStream, j, i);
        this.a = b59Var;
        this.d = new tk3(b59Var, (byte) 11);
        this.b = dl5Var;
        this.c = bl5Var;
    }

    public static String a(byte[] bArr, int i, xk5 xk5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (xk5Var != xk5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = xk5Var.b;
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
            String str = new String(bArr, 0, i, xk5Var.a.name());
            if (str.length() > 0 && str.charAt(0) == 65279) {
                return str.substring(1);
            }
            return str;
        } catch (Exception unused) {
            return "";
        }
    }

    public final xk5 b() {
        byte H = this.d.H();
        if (H != 0) {
            if (H != 1) {
                if (H != 2) {
                    if (H == 3) {
                        return xk5.UTF_8;
                    }
                    throw new Exception(mk9.k(H, "Invalid encoding: "));
                }
                return xk5.UTF_16BE;
            }
            return xk5.UTF_16;
        }
        return xk5.ISO_8859_1;
    }

    public final String c(int i, xk5 xk5Var) {
        if (i <= this.a.e()) {
            zk5 zk5Var = (zk5) e.get();
            byte[] bArr = zk5Var.a;
            if (i > bArr.length) {
                int length = bArr.length << 1;
                while (i > length) {
                    length <<= 1;
                }
                bArr = new byte[length];
                zk5Var.a = bArr;
            }
            int i2 = 0;
            while (i2 < i) {
                int read = ((i61) this.d.b).read(bArr, i2, i - i2);
                if (read > 0) {
                    i2 += read;
                } else {
                    throw new EOFException();
                }
            }
            return a(bArr, i, xk5Var, true);
        }
        throw new Exception(mk9.k(i, "Could not read fixed-length string of length: "));
    }

    public final String d(int i, xk5 xk5Var) {
        int min = Math.min(i, (int) this.a.e());
        zk5 zk5Var = (zk5) e.get();
        byte[] bArr = zk5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            zk5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte H = this.d.H();
            bArr[i3] = H;
            if (H == 0 && (xk5Var != xk5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                i2++;
                byte b = xk5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, xk5Var, false);
                }
            } else {
                i2 = 0;
            }
        }
        throw new Exception("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        b59 b59Var = this.a;
        sb.append(b59Var.b);
        sb.append(", ");
        sb.append(b59Var.e());
        sb.append(" left]");
        return sb.toString();
    }
}
