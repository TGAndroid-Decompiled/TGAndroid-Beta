package defpackage;

import java.io.EOFException;
import java.io.InputStream;
public final class hm5 {
    public static final ca4 e = new ca4((byte) 1);
    public final c79 a;
    public final km5 b;
    public final im5 c;
    public final mi4 d;

    public hm5(InputStream inputStream, long j, int i, km5 km5Var, im5 im5Var) {
        c79 c79Var = new c79(inputStream, j, i);
        this.a = c79Var;
        this.d = new mi4(c79Var, (byte) 8);
        this.b = km5Var;
        this.c = im5Var;
    }

    public static String a(byte[] bArr, int i, em5 em5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (em5Var != em5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = em5Var.b;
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
            String str = new String(bArr, 0, i, em5Var.a.name());
            if (str.length() > 0 && str.charAt(0) == 65279) {
                return str.substring(1);
            }
            return str;
        } catch (Exception unused) {
            return "";
        }
    }

    public final em5 b() {
        byte P = this.d.P();
        if (P != 0) {
            if (P != 1) {
                if (P != 2) {
                    if (P == 3) {
                        return em5.UTF_8;
                    }
                    throw new Exception(mm9.j(P, "Invalid encoding: "));
                }
                return em5.UTF_16BE;
            }
            return em5.UTF_16;
        }
        return em5.ISO_8859_1;
    }

    public final String c(int i, em5 em5Var) {
        if (i <= this.a.e()) {
            gm5 gm5Var = (gm5) e.get();
            byte[] bArr = gm5Var.a;
            if (i > bArr.length) {
                int length = bArr.length << 1;
                while (i > length) {
                    length <<= 1;
                }
                bArr = new byte[length];
                gm5Var.a = bArr;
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
            return a(bArr, i, em5Var, true);
        }
        throw new Exception(mm9.j(i, "Could not read fixed-length string of length: "));
    }

    public final String d(int i, em5 em5Var) {
        int min = Math.min(i, (int) this.a.e());
        gm5 gm5Var = (gm5) e.get();
        byte[] bArr = gm5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            gm5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte P = this.d.P();
            bArr[i3] = P;
            if (P == 0 && (em5Var != em5.UTF_16 || i2 != 0 || i3 % 2 == 0)) {
                i2++;
                byte b = em5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, em5Var, false);
                }
            } else {
                i2 = 0;
            }
        }
        throw new Exception("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        c79 c79Var = this.a;
        sb.append(c79Var.b);
        sb.append(", ");
        sb.append(c79Var.e());
        sb.append(" left]");
        return sb.toString();
    }
}
