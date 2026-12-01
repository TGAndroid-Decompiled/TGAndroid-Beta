package defpackage;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;
public class eof implements Iterable, Serializable {
    public static final eof c = new eof(lpf.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = unf.a;
    }

    public eof(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static void k(int i) {
        if ((47 | (i - 47)) >= 0) {
            return;
        }
        et3.g(mm9.j(i, "End index: 47 >= "));
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof eof) && j() == ((eof) obj).j()) {
                if (j() != 0) {
                    if (obj instanceof eof) {
                        eof eofVar = (eof) obj;
                        int i = this.a;
                        int i2 = eofVar.a;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int j = j();
                            if (j <= eofVar.j()) {
                                if (j <= eofVar.j()) {
                                    byte[] bArr = eofVar.b;
                                    int i3 = 0;
                                    int i4 = 0;
                                    while (i3 < j) {
                                        if (this.b[i3] == bArr[i4]) {
                                            i3++;
                                            i4++;
                                        }
                                    }
                                    return true;
                                }
                                ue6.j(m00.h(j, eofVar.j(), "Ran off end of other: 0, ", ", "));
                                return false;
                            }
                            s5d.c(j, j());
                            return false;
                        }
                    } else {
                        return obj.equals(this);
                    }
                } else {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public byte h(int i) {
        return this.b[i];
    }

    public final int hashCode() {
        int i = this.a;
        if (i == 0) {
            int j = j();
            Charset charset = lpf.a;
            int i2 = j;
            for (int i3 = 0; i3 < j; i3++) {
                i2 = (i2 * 31) + this.b[i3];
            }
            if (i2 == 0) {
                i2 = 1;
            }
            this.a = i2;
            return i2;
        }
        return i;
    }

    public byte i(int i) {
        return this.b[i];
    }

    @Override
    public final Iterator iterator() {
        return new w51(this);
    }

    public int j() {
        return this.b.length;
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int j = j();
        if (j() <= 50) {
            concat = hgf.a(this);
        } else {
            k(j());
            byte[] bArr = this.b;
            eof eofVar = new eof(bArr);
            k(bArr.length);
            concat = hgf.a(eofVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(j);
        sb.append(" contents=\"");
        return m00.k(sb, concat, "\">");
    }
}
