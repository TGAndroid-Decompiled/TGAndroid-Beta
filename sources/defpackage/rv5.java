package defpackage;

import java.io.EOFException;
import java.io.InputStream;
public final class rv5 {
    public static final kg4 e = new kg4((byte) 1);
    public final hk9 a;
    public final uv5 b;
    public final sv5 c;
    public final oo4 d;

    public rv5(InputStream inputStream, long j, int i, uv5 uv5Var, sv5 sv5Var) {
        hk9 hk9Var = new hk9(inputStream, j, i);
        this.a = hk9Var;
        this.d = new oo4(hk9Var, (byte) 9);
        this.b = uv5Var;
        this.c = sv5Var;
    }

    public static String a(byte[] bArr, int i, ov5 ov5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (ov5Var != ov5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = ov5Var.b;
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
            String str = new String(bArr, 0, i, ov5Var.a.name());
            if (str.length() > 0 && str.charAt(0) == 65279) {
                return str.substring(1);
            }
            return str;
        } catch (Exception unused) {
            return "";
        }
    }

    public final ov5 b() {
        byte H = this.d.H();
        if (H != 0) {
            if (H != 1) {
                if (H != 2) {
                    if (H == 3) {
                        return ov5.UTF_8;
                    }
                    throw new Exception(dg9.m(H, "Invalid encoding: "));
                }
                return ov5.UTF_16BE;
            }
            return ov5.UTF_16;
        }
        return ov5.ISO_8859_1;
    }

    public final String c(int i, ov5 ov5Var) {
        if (i <= this.a.f()) {
            qv5 qv5Var = (qv5) e.get();
            byte[] bArr = qv5Var.a;
            if (i > bArr.length) {
                int length = bArr.length << 1;
                while (i > length) {
                    length <<= 1;
                }
                bArr = new byte[length];
                qv5Var.a = bArr;
            }
            int i2 = 0;
            while (i2 < i) {
                int read = ((l81) this.d.b).read(bArr, i2, i - i2);
                if (read > 0) {
                    i2 += read;
                } else {
                    throw new EOFException();
                }
            }
            return a(bArr, i, ov5Var, true);
        }
        throw new Exception(dg9.m(i, "Could not read fixed-length string of length: "));
    }

    public final String d(int i, ov5 ov5Var) {
        int min = Math.min(i, (int) this.a.f());
        qv5 qv5Var = (qv5) e.get();
        byte[] bArr = qv5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            qv5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte H = this.d.H();
            bArr[i3] = H;
            if (H == 0 && (ov5Var != ov5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                i2++;
                byte b = ov5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, ov5Var, false);
                }
            } else {
                i2 = 0;
            }
        }
        throw new Exception("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        hk9 hk9Var = this.a;
        sb.append(hk9Var.b);
        sb.append(", ");
        sb.append(hk9Var.f());
        sb.append(" left]");
        return sb.toString();
    }
}
