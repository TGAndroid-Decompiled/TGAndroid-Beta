package defpackage;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;
public class rtf implements Iterable, Serializable {
    public static final rtf c = new rtf(yuf.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = htf.a;
    }

    public rtf(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static void k(int i) {
        if ((47 | (i - 47)) >= 0) {
            return;
        }
        wu3.g(ss9.j(i, "End index: 47 >= "));
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof rtf) && j() == ((rtf) obj).j()) {
                if (j() != 0) {
                    if (obj instanceof rtf) {
                        rtf rtfVar = (rtf) obj;
                        int i = this.a;
                        int i2 = rtfVar.a;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int j = j();
                            if (j <= rtfVar.j()) {
                                if (j <= rtfVar.j()) {
                                    byte[] bArr = rtfVar.b;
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
                                ji6.j(o40.i(j, rtfVar.j(), "Ran off end of other: 0, ", ", "));
                                return false;
                            }
                            sqf.a(j, j());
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
            Charset charset = yuf.a;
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
        return new w61(this);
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
            concat = dmf.a(this);
        } else {
            k(j());
            byte[] bArr = this.b;
            rtf rtfVar = new rtf(bArr);
            k(bArr.length);
            concat = dmf.a(rtfVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(j);
        sb.append(" contents=\"");
        return o40.l(sb, concat, "\">");
    }
}
