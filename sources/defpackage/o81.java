package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
public class o81 implements Iterable, Serializable {
    public static final o81 c = new o81(i46.b);
    public static final n81 d;
    public int a = 0;
    public final byte[] b;

    static {
        ?? r0;
        if (sl.a()) {
            r0 = new Object();
        } else {
            r0 = new Object();
        }
        d = r0;
    }

    public o81(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int g(int i, int i2, int i3) {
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

    public static o81 h(int i, int i2, byte[] bArr) {
        g(i, i + i2, bArr.length);
        return new o81(d.e(i, i2, bArr));
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof o81) && size() == ((o81) obj).size()) {
                if (size() != 0) {
                    if (obj instanceof o81) {
                        o81 o81Var = (o81) obj;
                        int i = this.a;
                        int i2 = o81Var.a;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int size = size();
                            if (size <= o81Var.size()) {
                                if (size <= o81Var.size()) {
                                    byte[] bArr = o81Var.b;
                                    int l = l() + size;
                                    int l2 = l();
                                    int l3 = o81Var.l();
                                    while (l2 < l) {
                                        if (this.b[l2] == bArr[l3]) {
                                            l2++;
                                            l3++;
                                        }
                                    }
                                    return true;
                                }
                                pod.h(o81Var.size(), bxb.l(size, "Ran off end of other: 0, ", ", "));
                                return false;
                            }
                            pod.c(size, size());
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
        return new l81(this);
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
        o81 m81Var;
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            concat = cof.a(this);
        } else {
            int g = g(0, 47, size());
            if (g == 0) {
                m81Var = c;
            } else {
                m81Var = new m81(this.b, l(), g);
            }
            concat = cof.a(m81Var).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return y50.k(sb, concat, "\">");
    }
}
