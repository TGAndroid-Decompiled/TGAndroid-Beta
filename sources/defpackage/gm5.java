package defpackage;

import java.io.EOFException;
import java.io.InputStream;
public final class gm5 {
    public static final ba4 e = new ba4((byte) 1);
    public final z69 a;
    public final jm5 b;
    public final hm5 c;
    public final li4 d;

    public gm5(InputStream inputStream, long j, int i, jm5 jm5Var, hm5 hm5Var) {
        z69 z69Var = new z69(inputStream, j, i);
        this.a = z69Var;
        this.d = new li4(z69Var, (byte) 8);
        this.b = jm5Var;
        this.c = hm5Var;
    }

    public static String a(byte[] bArr, int i, dm5 dm5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (dm5Var != dm5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = dm5Var.b;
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
            String str = new String(bArr, 0, i, dm5Var.a.name());
            if (str.length() > 0 && str.charAt(0) == 65279) {
                return str.substring(1);
            }
            return str;
        } catch (Exception unused) {
            return "";
        }
    }

    public final dm5 b() {
        byte P = this.d.P();
        if (P != 0) {
            if (P != 1) {
                if (P != 2) {
                    if (P == 3) {
                        return dm5.UTF_8;
                    }
                    throw new Exception(jm9.j(P, "Invalid encoding: "));
                }
                return dm5.UTF_16BE;
            }
            return dm5.UTF_16;
        }
        return dm5.ISO_8859_1;
    }

    public final String c(int i, dm5 dm5Var) {
        if (i <= this.a.e()) {
            fm5 fm5Var = (fm5) e.get();
            byte[] bArr = fm5Var.a;
            if (i > bArr.length) {
                int length = bArr.length << 1;
                while (i > length) {
                    length <<= 1;
                }
                bArr = new byte[length];
                fm5Var.a = bArr;
            }
            int i2 = 0;
            while (i2 < i) {
                int read = ((u51) this.d.b).read(bArr, i2, i - i2);
                if (read > 0) {
                    i2 += read;
                } else {
                    throw new EOFException();
                }
            }
            return a(bArr, i, dm5Var, true);
        }
        throw new Exception(jm9.j(i, "Could not read fixed-length string of length: "));
    }

    public final String d(int i, dm5 dm5Var) {
        int min = Math.min(i, (int) this.a.e());
        fm5 fm5Var = (fm5) e.get();
        byte[] bArr = fm5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            fm5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte P = this.d.P();
            bArr[i3] = P;
            if (P == 0 && (dm5Var != dm5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                i2++;
                byte b = dm5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, dm5Var, false);
                }
            } else {
                i2 = 0;
            }
        }
        throw new Exception("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        z69 z69Var = this.a;
        sb.append(z69Var.b);
        sb.append(", ");
        sb.append(z69Var.e());
        sb.append(" left]");
        return sb.toString();
    }
}
