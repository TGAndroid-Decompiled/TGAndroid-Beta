package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
public class h71 implements Iterable, Serializable {
    public static final h71 c = new h71(qy5.b);
    public static final g71 d;
    public int a = 0;
    public final byte[] b;

    static {
        d5i d5iVar;
        if (dl.a()) {
            d5iVar = new d5i((byte) 15);
        } else {
            d5iVar = new Object();
        }
        d = d5iVar;
    }

    public h71(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int g(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) < 0) {
            if (i >= 0) {
                if (i2 < i) {
                    bs3.d(h50.h(i, i2, "Beginning index larger than ending index: ", ", "));
                    return 0;
                }
                bs3.d(h50.h(i2, i3, "End index: ", " >= "));
                return 0;
            }
            bs3.d(sh4.p(i, "Beginning index: ", " < 0"));
            return 0;
        }
        return i4;
    }

    public static h71 h(int i, int i2, byte[] bArr) {
        g(i, i + i2, bArr.length);
        return new h71(d.d(i, i2, bArr));
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof h71) && size() == ((h71) obj).size()) {
                if (size() != 0) {
                    if (obj instanceof h71) {
                        h71 h71Var = (h71) obj;
                        int i = this.a;
                        int i2 = h71Var.a;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int size = size();
                            if (size <= h71Var.size()) {
                                if (size <= h71Var.size()) {
                                    byte[] bArr = h71Var.b;
                                    int l = l() + size;
                                    int l2 = l();
                                    int l3 = h71Var.l();
                                    while (l2 < l) {
                                        if (this.b[l2] == bArr[l3]) {
                                            l2++;
                                            l3++;
                                        }
                                    }
                                    return true;
                                }
                                i3g.h(h71Var.size(), mob.m(size, "Ran off end of other: 0, ", ", "));
                                return false;
                            }
                            i3g.c(size, size());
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
        return new e71(this);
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
        h71 f71Var;
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            concat = r3i.a(this);
        } else {
            int g = g(0, 47, size());
            if (g == 0) {
                f71Var = c;
            } else {
                f71Var = new f71(this.b, l(), g);
            }
            concat = r3i.a(f71Var).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return h50.k(sb, concat, "\">");
    }
}
