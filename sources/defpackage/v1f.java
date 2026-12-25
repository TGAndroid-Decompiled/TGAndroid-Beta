package defpackage;

import java.io.ByteArrayInputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
public class v1f implements Iterable, Serializable {
    public static final v1f c = new v1f(e4f.a);
    public int a = 0;
    public final byte[] b;

    static {
        int i = g0f.a;
    }

    public v1f(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int n(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) < 0) {
            if (i >= 0) {
                if (i2 < i) {
                    fv3.g(y50.h(i, i2, "Beginning index larger than ending index: ", ", "));
                    return 0;
                }
                fv3.g(y50.h(i2, i3, "End index: ", " >= "));
                return 0;
            }
            fv3.g(pl4.p(i, "Beginning index: ", " < 0"));
            return 0;
        }
        return i4;
    }

    public static v1f o(int i, byte[] bArr) {
        n(0, i, bArr.length);
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        return new v1f(bArr2);
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof v1f) && k() == ((v1f) obj).k()) {
                if (k() != 0) {
                    if (obj instanceof v1f) {
                        v1f v1fVar = (v1f) obj;
                        int i = this.a;
                        int i2 = v1fVar.a;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int k = k();
                            if (k <= v1fVar.k()) {
                                if (k <= v1fVar.k()) {
                                    byte[] bArr = v1fVar.b;
                                    int h = h() + k;
                                    int h2 = h();
                                    int h3 = v1fVar.h();
                                    while (h2 < h) {
                                        if (this.b[h2] == bArr[h3]) {
                                            h2++;
                                            h3++;
                                        }
                                    }
                                    return true;
                                }
                                to6.k(y50.h(k, v1fVar.k(), "Ran off end of other: 0, ", ", "));
                                return false;
                            }
                            pod.c(k, k());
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
        return 0;
    }

    public final int hashCode() {
        int i = this.a;
        if (i == 0) {
            int k = k();
            int h = h();
            byte[] bArr = e4f.a;
            int i2 = k;
            for (int i3 = h; i3 < h + k; i3++) {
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
        return new l81(this);
    }

    public int k() {
        return this.b.length;
    }

    public void l(int i, byte[] bArr) {
        System.arraycopy(this.b, 0, bArr, 0, i);
    }

    public final ByteArrayInputStream m() {
        return new ByteArrayInputStream(this.b, h(), k());
    }

    public final byte[] p() {
        int k = k();
        if (k == 0) {
            return e4f.a;
        }
        byte[] bArr = new byte[k];
        l(k, bArr);
        return bArr;
    }

    public final String toString() {
        v1f e1fVar;
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int k = k();
        if (k() <= 50) {
            concat = zuf.a(this);
        } else {
            int n = n(0, 47, k());
            if (n == 0) {
                e1fVar = c;
            } else {
                e1fVar = new e1f(this.b, h(), n);
            }
            concat = zuf.a(e1fVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(k);
        sb.append(" contents=\"");
        return y50.k(sb, concat, "\">");
    }
}
