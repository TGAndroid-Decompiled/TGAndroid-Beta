package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
public class q81 implements Iterable, Serializable {
    public static final q81 c = new q81(l46.b);
    public static final p81 d;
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

    public q81(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int g(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) < 0) {
            if (i >= 0) {
                if (i2 < i) {
                    hv3.e(y50.h(i, i2, "Beginning index larger than ending index: ", ", "));
                    return 0;
                }
                hv3.e(y50.h(i2, i3, "End index: ", " >= "));
                return 0;
            }
            hv3.e(rl4.p(i, "Beginning index: ", " < 0"));
            return 0;
        }
        return i4;
    }

    public static q81 h(int i, int i2, byte[] bArr) {
        g(i, i + i2, bArr.length);
        return new q81(d.e(i, i2, bArr));
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof q81) && size() == ((q81) obj).size()) {
                if (size() != 0) {
                    if (obj instanceof q81) {
                        q81 q81Var = (q81) obj;
                        int i = this.a;
                        int i2 = q81Var.a;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int size = size();
                            if (size <= q81Var.size()) {
                                if (size <= q81Var.size()) {
                                    byte[] bArr = q81Var.b;
                                    int l = l() + size;
                                    int l2 = l();
                                    int l3 = q81Var.l();
                                    while (l2 < l) {
                                        if (this.b[l2] == bArr[l3]) {
                                            l2++;
                                            l3++;
                                        }
                                    }
                                    return true;
                                }
                                uod.h(q81Var.size(), xyb.k(size, "Ran off end of other: 0, ", ", "));
                                return false;
                            }
                            uod.c(size, size());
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
        return new n81(this);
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
        q81 o81Var;
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            concat = ipf.a(this);
        } else {
            int g = g(0, 47, size());
            if (g == 0) {
                o81Var = c;
            } else {
                o81Var = new o81(this.b, l(), g);
            }
            concat = ipf.a(o81Var).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return y50.k(sb, concat, "\">");
    }
}
