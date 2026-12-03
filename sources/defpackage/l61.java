package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
public class l61 implements Iterable, Serializable {
    public static final l61 c = new l61(jv5.b);
    public static final k61 d;
    public int a = 0;
    public final byte[] b;

    static {
        k61 wgfVar;
        if (ek.a()) {
            wgfVar = new lpf((byte) 14);
        } else {
            wgfVar = new wgf((byte) 14);
        }
        d = wgfVar;
    }

    public l61(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int i(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) < 0) {
            if (i >= 0) {
                if (i2 < i) {
                    xt3.g(z00.h(i, i2, "Beginning index larger than ending index: ", ", "));
                    return 0;
                }
                xt3.g(z00.h(i2, i3, "End index: ", " >= "));
                return 0;
            }
            xt3.g(ig4.n(i, "Beginning index: ", " < 0"));
            return 0;
        }
        return i4;
    }

    public static l61 j(int i, int i2, byte[] bArr) {
        i(i, i + i2, bArr.length);
        return new l61(d.j(i, i2, bArr));
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof l61) && size() == ((l61) obj).size()) {
                if (size() != 0) {
                    if (obj instanceof l61) {
                        l61 l61Var = (l61) obj;
                        int i = this.a;
                        int i2 = l61Var.a;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int size = size();
                            if (size <= l61Var.size()) {
                                if (size <= l61Var.size()) {
                                    byte[] bArr = l61Var.b;
                                    int l = l() + size;
                                    int l2 = l();
                                    int l3 = l61Var.l();
                                    while (l2 < l) {
                                        if (this.b[l2] == bArr[l3]) {
                                            l2++;
                                            l3++;
                                        }
                                    }
                                    return true;
                                }
                                g7d.h(l61Var.size(), cn9.m(size, "Ran off end of other: 0, ", ", "));
                                return false;
                            }
                            g7d.c(size, size());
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
        return new i61(this);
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
        l61 j61Var;
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            concat = s6f.a(this);
        } else {
            int i = i(0, 47, size());
            if (i == 0) {
                j61Var = c;
            } else {
                j61Var = new j61(this.b, l(), i);
            }
            concat = s6f.a(j61Var).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return z00.k(sb, concat, "\">");
    }
}
