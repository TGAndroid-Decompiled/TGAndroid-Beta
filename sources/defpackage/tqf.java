package defpackage;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;
public class tqf implements Iterable, Serializable {
    public static final tqf c = new tqf(asf.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = jqf.a;
    }

    public tqf(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static void k(int i) {
        if ((47 | (i - 47)) >= 0) {
            return;
        }
        zt3.g(io9.j(i, "End index: 47 >= "));
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof tqf) && j() == ((tqf) obj).j()) {
                if (j() != 0) {
                    if (obj instanceof tqf) {
                        tqf tqfVar = (tqf) obj;
                        int i = this.a;
                        int i2 = tqfVar.a;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int j = j();
                            if (j <= tqfVar.j()) {
                                if (j <= tqfVar.j()) {
                                    byte[] bArr = tqfVar.b;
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
                                zf6.i(a10.h(j, tqfVar.j(), "Ran off end of other: 0, ", ", "));
                                return false;
                            }
                            b8d.c(j, j());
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
            Charset charset = asf.a;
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
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int j = j();
        if (j() <= 50) {
            concat = bjf.a(this);
        } else {
            k(j());
            byte[] bArr = this.b;
            tqf tqfVar = new tqf(bArr);
            k(bArr.length);
            concat = bjf.a(tqfVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(j);
        sb.append(" contents=\"");
        return a10.k(sb, concat, "\">");
    }
}
