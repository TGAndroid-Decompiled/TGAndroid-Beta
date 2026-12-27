package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
public class k81 implements Iterable, Serializable {
    public static final k81 c = new k81(d46.b);
    public static final j81 d;
    public int a = 0;
    public final byte[] b;

    static {
        ?? r0;
        if (ql.a()) {
            r0 = new Object();
        } else {
            r0 = new Object();
        }
        d = r0;
    }

    public k81(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int g(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) < 0) {
            if (i >= 0) {
                if (i2 < i) {
                    bv3.d(w50.h(i, i2, "Beginning index larger than ending index: ", ", "));
                    return 0;
                }
                bv3.d(w50.h(i2, i3, "End index: ", " >= "));
                return 0;
            }
            bv3.d(kl4.p(i, "Beginning index: ", " < 0"));
            return 0;
        }
        return i4;
    }

    public static k81 h(int i, int i2, byte[] bArr) {
        g(i, i + i2, bArr.length);
        return new k81(d.e(i, i2, bArr));
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof k81) && size() == ((k81) obj).size()) {
                if (size() != 0) {
                    if (obj instanceof k81) {
                        k81 k81Var = (k81) obj;
                        int i = this.a;
                        int i2 = k81Var.a;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int size = size();
                            if (size <= k81Var.size()) {
                                if (size <= k81Var.size()) {
                                    byte[] bArr = k81Var.b;
                                    int l = l() + size;
                                    int l2 = l();
                                    int l3 = k81Var.l();
                                    while (l2 < l) {
                                        if (this.b[l2] == bArr[l3]) {
                                            l2++;
                                            l3++;
                                        }
                                    }
                                    return true;
                                }
                                yaf.g(k81Var.size(), ayb.l(size, "Ran off end of other: 0, ", ", "));
                                return false;
                            }
                            yaf.b(size, size());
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

    public final int hashCode() {
        int i = this.a;
        if (i == 0) {
            int size = size();
            int l = l();
            int i2 = size;
            for (int i3 = l; i3 < l + size; i3++) {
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
        return new h81(this);
    }

    public void k(int i, byte[] bArr) {
        System.arraycopy(this.b, 0, bArr, 0, i);
    }

    public int l() {
        return 0;
    }

    public byte m(int i) {
        return this.b[i];
    }

    public int size() {
        return this.b.length;
    }

    public final String toString() {
        k81 i81Var;
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            concat = z8h.a(this);
        } else {
            int g = g(0, 47, size());
            if (g == 0) {
                i81Var = c;
            } else {
                i81Var = new i81(this.b, l(), g);
            }
            concat = z8h.a(i81Var).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return w50.k(sb, concat, "\">");
    }
}
