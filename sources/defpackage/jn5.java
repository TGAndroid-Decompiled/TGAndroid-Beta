package defpackage;

import java.io.EOFException;
import java.io.InputStream;
public final class jn5 {
    public static final va4 e = new va4((byte) 1);
    public final f99 a;
    public final mn5 b;
    public final kn5 c;
    public final qj4 d;

    public jn5(InputStream inputStream, long j, int i, mn5 mn5Var, kn5 kn5Var) {
        f99 f99Var = new f99(inputStream, j, i);
        this.a = f99Var;
        this.d = new qj4(f99Var, (byte) 8);
        this.b = mn5Var;
        this.c = kn5Var;
    }

    public static String a(byte[] bArr, int i, gn5 gn5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (gn5Var != gn5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = gn5Var.b;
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
            String str = new String(bArr, 0, i, gn5Var.a.name());
            if (str.length() > 0 && str.charAt(0) == 65279) {
                return str.substring(1);
            }
            return str;
        } catch (Exception unused) {
            return "";
        }
    }

    public final gn5 b() {
        byte R = this.d.R();
        if (R != 0) {
            if (R != 1) {
                if (R != 2) {
                    if (R == 3) {
                        return gn5.UTF_8;
                    }
                    throw new Exception(io9.j(R, "Invalid encoding: "));
                }
                return gn5.UTF_16BE;
            }
            return gn5.UTF_16;
        }
        return gn5.ISO_8859_1;
    }

    public final String c(int i, gn5 gn5Var) {
        if (i <= this.a.e()) {
            in5 in5Var = (in5) e.get();
            byte[] bArr = in5Var.a;
            if (i > bArr.length) {
                int length = bArr.length << 1;
                while (i > length) {
                    length <<= 1;
                }
                bArr = new byte[length];
                in5Var.a = bArr;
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
            return a(bArr, i, gn5Var, true);
        }
        throw new Exception(io9.j(i, "Could not read fixed-length string of length: "));
    }

    public final String d(int i, gn5 gn5Var) {
        int min = Math.min(i, (int) this.a.e());
        in5 in5Var = (in5) e.get();
        byte[] bArr = in5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            in5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte R = this.d.R();
            bArr[i3] = R;
            if (R == 0 && (gn5Var != gn5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                i2++;
                byte b = gn5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, gn5Var, false);
                }
            } else {
                i2 = 0;
            }
        }
        throw new Exception("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        f99 f99Var = this.a;
        sb.append(f99Var.b);
        sb.append(", ");
        sb.append(f99Var.e());
        sb.append(" left]");
        return sb.toString();
    }
}
