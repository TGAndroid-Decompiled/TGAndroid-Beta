package defpackage;

import java.io.EOFException;
import java.io.InputStream;
public final class tp5 {
    public static final nc4 e = new nc4((byte) 1);
    public final bb9 a;
    public final wp5 b;
    public final up5 c;
    public final mk4 d;

    public tp5(InputStream inputStream, long j, int i, wp5 wp5Var, up5 up5Var) {
        bb9 bb9Var = new bb9(inputStream, j, i);
        this.a = bb9Var;
        this.d = new mk4(bb9Var);
        this.b = wp5Var;
        this.c = up5Var;
    }

    public static String a(byte[] bArr, int i, qp5 qp5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (qp5Var != qp5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = qp5Var.b;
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
            String str = new String(bArr, 0, i, qp5Var.a.name());
            if (str.length() > 0 && str.charAt(0) == 65279) {
                return str.substring(1);
            }
            return str;
        } catch (Exception unused) {
            return "";
        }
    }

    public final qp5 b() {
        byte c2 = this.d.c2();
        if (c2 != 0) {
            if (c2 != 1) {
                if (c2 != 2) {
                    if (c2 == 3) {
                        return qp5.UTF_8;
                    }
                    throw new Exception(emb.j(c2, "Invalid encoding: "));
                }
                return qp5.UTF_16BE;
            }
            return qp5.UTF_16;
        }
        return qp5.ISO_8859_1;
    }

    public final String c(int i, qp5 qp5Var) {
        if (i <= this.a.f()) {
            sp5 sp5Var = (sp5) e.get();
            byte[] bArr = sp5Var.a;
            if (i > bArr.length) {
                int length = bArr.length << 1;
                while (i > length) {
                    length <<= 1;
                }
                bArr = new byte[length];
                sp5Var.a = bArr;
            }
            int i2 = 0;
            while (i2 < i) {
                int read = ((b71) this.d.a).read(bArr, i2, i - i2);
                if (read > 0) {
                    i2 += read;
                } else {
                    throw new EOFException();
                }
            }
            return a(bArr, i, qp5Var, true);
        }
        throw new Exception(emb.j(i, "Could not read fixed-length string of length: "));
    }

    public final String d(int i, qp5 qp5Var) {
        int min = Math.min(i, (int) this.a.f());
        sp5 sp5Var = (sp5) e.get();
        byte[] bArr = sp5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            sp5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte c2 = this.d.c2();
            bArr[i3] = c2;
            if (c2 == 0 && (qp5Var != qp5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                i2++;
                byte b = qp5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, qp5Var, false);
                }
            } else {
                i2 = 0;
            }
        }
        throw new Exception("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        bb9 bb9Var = this.a;
        sb.append(bb9Var.b);
        sb.append(", ");
        sb.append(bb9Var.f());
        sb.append(" left]");
        return sb.toString();
    }
}
