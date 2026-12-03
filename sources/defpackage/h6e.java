package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
public class h6e implements Iterable, Serializable {
    public static final h6e c = new h6e(pee.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = m3e.a;
    }

    public h6e(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int k(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) < 0) {
            if (i >= 0) {
                if (i2 < i) {
                    yt3.g(a10.h(i, i2, "Beginning index larger than ending index: ", ", "));
                    return 0;
                }
                yt3.g(a10.h(i2, i3, "End index: ", " >= "));
                return 0;
            }
            yt3.g(en4.n(i, "Beginning index: ", " < 0"));
            return 0;
        }
        return i4;
    }

    public static h6e l(int i, int i2, byte[] bArr) {
        k(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new h6e(bArr2);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof h6e) && j() == ((h6e) obj).j()) {
                if (j() != 0) {
                    if (obj instanceof h6e) {
                        h6e h6eVar = (h6e) obj;
                        int i = this.a;
                        int i2 = h6eVar.a;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int j = j();
                            if (j <= h6eVar.j()) {
                                if (j <= h6eVar.j()) {
                                    byte[] bArr = h6eVar.b;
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
                                pf6.i(a10.h(j, h6eVar.j(), "Ran off end of other: 0, ", ", "));
                                return false;
                            }
                            h7d.c(j, j());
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
        return new j61(this);
    }

    public int j() {
        return this.b.length;
    }

    public final String toString() {
        h6e m5eVar;
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int j = j();
        if (j() <= 50) {
            concat = tdf.a(this);
        } else {
            int k = k(0, 47, j());
            if (k == 0) {
                m5eVar = c;
            } else {
                m5eVar = new m5e(k, this.b);
            }
            concat = tdf.a(m5eVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(j);
        sb.append(" contents=\"");
        return a10.k(sb, concat, "\">");
    }
}
