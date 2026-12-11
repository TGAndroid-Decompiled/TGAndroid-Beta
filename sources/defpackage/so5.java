package defpackage;

import java.io.EOFException;
import java.io.InputStream;
public final class so5 {
    public static final cb4 e = new cb4((byte) 1);
    public final ka9 a;
    public final vo5 b;
    public final to5 c;
    public final fj4 d;

    public so5(InputStream inputStream, long j, int i, vo5 vo5Var, to5 to5Var) {
        ka9 ka9Var = new ka9(inputStream, j, i);
        this.a = ka9Var;
        this.d = new fj4(ka9Var, (byte) 10);
        this.b = vo5Var;
        this.c = to5Var;
    }

    public static String a(byte[] bArr, int i, po5 po5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (po5Var != po5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = po5Var.b;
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
            String str = new String(bArr, 0, i, po5Var.a.name());
            if (str.length() > 0 && str.charAt(0) == 65279) {
                return str.substring(1);
            }
            return str;
        } catch (Exception unused) {
            return "";
        }
    }

    public final po5 b() {
        byte X = this.d.X();
        if (X != 0) {
            if (X != 1) {
                if (X != 2) {
                    if (X == 3) {
                        return po5.UTF_8;
                    }
                    throw new Exception(gp9.k(X, "Invalid encoding: "));
                }
                return po5.UTF_16BE;
            }
            return po5.UTF_16;
        }
        return po5.ISO_8859_1;
    }

    public final String c(int i, po5 po5Var) {
        if (i <= this.a.e()) {
            ro5 ro5Var = (ro5) e.get();
            byte[] bArr = ro5Var.a;
            if (i > bArr.length) {
                int length = bArr.length << 1;
                while (i > length) {
                    length <<= 1;
                }
                bArr = new byte[length];
                ro5Var.a = bArr;
            }
            int i2 = 0;
            while (i2 < i) {
                int read = ((r61) this.d.b).read(bArr, i2, i - i2);
                if (read > 0) {
                    i2 += read;
                } else {
                    throw new EOFException();
                }
            }
            return a(bArr, i, po5Var, true);
        }
        throw new Exception(gp9.k(i, "Could not read fixed-length string of length: "));
    }

    public final String d(int i, po5 po5Var) {
        int min = Math.min(i, (int) this.a.e());
        ro5 ro5Var = (ro5) e.get();
        byte[] bArr = ro5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            ro5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte X = this.d.X();
            bArr[i3] = X;
            if (X == 0 && (po5Var != po5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                i2++;
                byte b = po5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, po5Var, false);
                }
            } else {
                i2 = 0;
            }
        }
        throw new Exception("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        ka9 ka9Var = this.a;
        sb.append(ka9Var.b);
        sb.append(", ");
        sb.append(ka9Var.e());
        sb.append(" left]");
        return sb.toString();
    }
}
