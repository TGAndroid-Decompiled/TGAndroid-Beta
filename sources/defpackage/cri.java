package defpackage;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;
public class cri implements Iterable, Serializable {
    public static final cri c = new cri(jsi.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = sqi.a;
    }

    public cri(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static void k(int i) {
        if ((47 | (i - 47)) >= 0) {
            return;
        }
        lq3.d(loa.k(i, "End index: 47 >= "));
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof cri) && h() == ((cri) obj).h()) {
                if (h() != 0) {
                    if (obj instanceof cri) {
                        cri criVar = (cri) obj;
                        int i = this.a;
                        int i2 = criVar.a;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int h = h();
                            if (h <= criVar.h()) {
                                if (h <= criVar.h()) {
                                    byte[] bArr = criVar.b;
                                    int i3 = 0;
                                    int i4 = 0;
                                    while (i3 < h) {
                                        if (this.b[i3] == bArr[i4]) {
                                            i3++;
                                            i4++;
                                        }
                                    }
                                    return true;
                                }
                                qf6.j(c50.h(h, criVar.h(), "Ran off end of other: 0, ", ", "));
                                return false;
                            }
                            scg.b(h, h());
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

    public byte g(int i) {
        return this.b[i];
    }

    public int h() {
        return this.b.length;
    }

    public final int hashCode() {
        int i = this.a;
        if (i == 0) {
            int h = h();
            Charset charset = jsi.a;
            int i2 = h;
            for (int i3 = 0; i3 < h; i3++) {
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

    @Override
    public final Iterator iterator() {
        return new s61(this);
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int h = h();
        if (h() <= 50) {
            concat = xmi.a(this);
        } else {
            k(h());
            byte[] bArr = this.b;
            cri criVar = new cri(bArr);
            k(bArr.length);
            concat = xmi.a(criVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(h);
        sb.append(" contents=\"");
        return c50.k(sb, concat, "\">");
    }
}
