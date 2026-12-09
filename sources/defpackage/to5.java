package defpackage;

import java.io.EOFException;
import java.io.InputStream;
public final class to5 {
    public static final db4 e = new db4((byte) 1);
    public final ta9 a;
    public final wo5 b;
    public final uo5 c;
    public final so4 d;

    public to5(InputStream inputStream, long j, int i, wo5 wo5Var, uo5 uo5Var) {
        ta9 ta9Var = new ta9(inputStream, j, i);
        this.a = ta9Var;
        this.d = new so4(ta9Var, (byte) 8);
        this.b = wo5Var;
        this.c = uo5Var;
    }

    public static String a(byte[] bArr, int i, qo5 qo5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (qo5Var != qo5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = qo5Var.b;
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
            String str = new String(bArr, 0, i, qo5Var.a.name());
            if (str.length() > 0 && str.charAt(0) == 65279) {
                return str.substring(1);
            }
            return str;
        } catch (Exception unused) {
            return "";
        }
    }

    public final qo5 b() {
        byte K = this.d.K();
        if (K != 0) {
            if (K != 1) {
                if (K != 2) {
                    if (K == 3) {
                        return qo5.UTF_8;
                    }
                    throw new Exception(op9.k(K, "Invalid encoding: "));
                }
                return qo5.UTF_16BE;
            }
            return qo5.UTF_16;
        }
        return qo5.ISO_8859_1;
    }

    public final String c(int i, qo5 qo5Var) {
        if (i <= this.a.e()) {
            so5 so5Var = (so5) e.get();
            byte[] bArr = so5Var.a;
            if (i > bArr.length) {
                int length = bArr.length << 1;
                while (i > length) {
                    length <<= 1;
                }
                bArr = new byte[length];
                so5Var.a = bArr;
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
            return a(bArr, i, qo5Var, true);
        }
        throw new Exception(op9.k(i, "Could not read fixed-length string of length: "));
    }

    public final String d(int i, qo5 qo5Var) {
        int min = Math.min(i, (int) this.a.e());
        so5 so5Var = (so5) e.get();
        byte[] bArr = so5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            so5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte K = this.d.K();
            bArr[i3] = K;
            if (K == 0 && (qo5Var != qo5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                i2++;
                byte b = qo5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, qo5Var, false);
                }
            } else {
                i2 = 0;
            }
        }
        throw new Exception("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        ta9 ta9Var = this.a;
        sb.append(ta9Var.b);
        sb.append(", ");
        sb.append(ta9Var.e());
        sb.append(" left]");
        return sb.toString();
    }
}
