package defpackage;

import java.io.EOFException;
import java.io.InputStream;
public final class iv5 {
    public static final dg4 e = new dg4((byte) 1);
    public final ck9 a;
    public final lv5 b;
    public final jv5 c;
    public final hk3 d;

    public iv5(InputStream inputStream, long j, int i, lv5 lv5Var, jv5 jv5Var) {
        ck9 ck9Var = new ck9(inputStream, j, i);
        this.a = ck9Var;
        this.d = new hk3(ck9Var, (byte) 15);
        this.b = lv5Var;
        this.c = jv5Var;
    }

    public static String a(byte[] bArr, int i, fv5 fv5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (fv5Var != fv5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = fv5Var.b;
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
            String str = new String(bArr, 0, i, fv5Var.a.name());
            if (str.length() > 0 && str.charAt(0) == 65279) {
                return str.substring(1);
            }
            return str;
        } catch (Exception unused) {
            return "";
        }
    }

    public final fv5 b() {
        byte R = this.d.R();
        if (R != 0) {
            if (R != 1) {
                if (R != 2) {
                    if (R == 3) {
                        return fv5.UTF_8;
                    }
                    throw new Exception(ayb.i(R, "Invalid encoding: "));
                }
                return fv5.UTF_16BE;
            }
            return fv5.UTF_16;
        }
        return fv5.ISO_8859_1;
    }

    public final String c(int i, fv5 fv5Var) {
        if (i <= this.a.f()) {
            hv5 hv5Var = (hv5) e.get();
            byte[] bArr = hv5Var.a;
            if (i > bArr.length) {
                int length = bArr.length << 1;
                while (i > length) {
                    length <<= 1;
                }
                bArr = new byte[length];
                hv5Var.a = bArr;
            }
            int i2 = 0;
            while (i2 < i) {
                int read = ((f81) this.d.b).read(bArr, i2, i - i2);
                if (read > 0) {
                    i2 += read;
                } else {
                    throw new EOFException();
                }
            }
            return a(bArr, i, fv5Var, true);
        }
        throw new Exception(ayb.i(i, "Could not read fixed-length string of length: "));
    }

    public final String d(int i, fv5 fv5Var) {
        int min = Math.min(i, (int) this.a.f());
        hv5 hv5Var = (hv5) e.get();
        byte[] bArr = hv5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            hv5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte R = this.d.R();
            bArr[i3] = R;
            if (R == 0 && (fv5Var != fv5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                i2++;
                byte b = fv5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, fv5Var, false);
                }
            } else {
                i2 = 0;
            }
        }
        throw new Exception("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        ck9 ck9Var = this.a;
        sb.append(ck9Var.b);
        sb.append(", ");
        sb.append(ck9Var.f());
        sb.append(" left]");
        return sb.toString();
    }
}
