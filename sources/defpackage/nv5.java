package defpackage;

import java.io.EOFException;
import java.io.InputStream;
public final class nv5 {
    public static final ig4 e = new ig4((byte) 1);
    public final hj9 a;
    public final qv5 b;
    public final ov5 c;
    public final mo4 d;

    public nv5(InputStream inputStream, long j, int i, qv5 qv5Var, ov5 ov5Var) {
        hj9 hj9Var = new hj9(inputStream, j, i);
        this.a = hj9Var;
        this.d = new mo4(hj9Var, (byte) 9);
        this.b = qv5Var;
        this.c = ov5Var;
    }

    public static String a(byte[] bArr, int i, kv5 kv5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (kv5Var != kv5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = kv5Var.b;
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
            String str = new String(bArr, 0, i, kv5Var.a.name());
            if (str.length() > 0 && str.charAt(0) == 65279) {
                return str.substring(1);
            }
            return str;
        } catch (Exception unused) {
            return "";
        }
    }

    public final kv5 b() {
        byte H = this.d.H();
        if (H != 0) {
            if (H != 1) {
                if (H != 2) {
                    if (H == 3) {
                        return kv5.UTF_8;
                    }
                    throw new Exception(bxb.i(H, "Invalid encoding: "));
                }
                return kv5.UTF_16BE;
            }
            return kv5.UTF_16;
        }
        return kv5.ISO_8859_1;
    }

    public final String c(int i, kv5 kv5Var) {
        if (i <= this.a.f()) {
            mv5 mv5Var = (mv5) e.get();
            byte[] bArr = mv5Var.a;
            if (i > bArr.length) {
                int length = bArr.length << 1;
                while (i > length) {
                    length <<= 1;
                }
                bArr = new byte[length];
                mv5Var.a = bArr;
            }
            int i2 = 0;
            while (i2 < i) {
                int read = ((j81) this.d.b).read(bArr, i2, i - i2);
                if (read > 0) {
                    i2 += read;
                } else {
                    throw new EOFException();
                }
            }
            return a(bArr, i, kv5Var, true);
        }
        throw new Exception(bxb.i(i, "Could not read fixed-length string of length: "));
    }

    public final String d(int i, kv5 kv5Var) {
        int min = Math.min(i, (int) this.a.f());
        mv5 mv5Var = (mv5) e.get();
        byte[] bArr = mv5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            mv5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte H = this.d.H();
            bArr[i3] = H;
            if (H == 0 && (kv5Var != kv5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                i2++;
                byte b = kv5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, kv5Var, false);
                }
            } else {
                i2 = 0;
            }
        }
        throw new Exception("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        hj9 hj9Var = this.a;
        sb.append(hj9Var.b);
        sb.append(", ");
        sb.append(hj9Var.f());
        sb.append(" left]");
        return sb.toString();
    }
}
