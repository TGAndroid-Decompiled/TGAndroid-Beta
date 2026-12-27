package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
public class mug implements Serializable, Iterable {
    public static final mug c = new mug(a0h.b);
    public static final itg d;
    public int a = 0;
    public final byte[] b;

    static {
        q7f q7fVar;
        if (dqg.a()) {
            q7fVar = new q7f((byte) 4);
        } else {
            q7fVar = new Object();
        }
        d = q7fVar;
    }

    public mug(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static mug h(int i, int i2, byte[] bArr) {
        l(i, i + i2, bArr.length);
        return new mug(d.a(i, i2, bArr));
    }

    public static int l(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) < 0) {
            if (i >= 0) {
                if (i2 < i) {
                    StringBuilder sb = new StringBuilder(66);
                    sb.append("Beginning index larger than ending index: ");
                    sb.append(i);
                    sb.append(", ");
                    sb.append(i2);
                    throw new IndexOutOfBoundsException(sb.toString());
                }
                StringBuilder sb2 = new StringBuilder(37);
                sb2.append("End index: ");
                sb2.append(i2);
                sb2.append(" >= ");
                sb2.append(i3);
                throw new IndexOutOfBoundsException(sb2.toString());
            }
            StringBuilder sb3 = new StringBuilder(32);
            sb3.append("Beginning index: ");
            sb3.append(i);
            sb3.append(" < 0");
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        return i4;
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof mug) && g() == ((mug) obj).g()) {
                if (g() != 0) {
                    if (obj instanceof mug) {
                        mug mugVar = (mug) obj;
                        int i = this.a;
                        int i2 = mugVar.a;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int g = g();
                            if (g <= mugVar.g()) {
                                if (g <= mugVar.g()) {
                                    byte[] bArr = mugVar.b;
                                    int m = m() + g;
                                    int m2 = m();
                                    int m3 = mugVar.m();
                                    while (m2 < m) {
                                        if (this.b[m2] != bArr[m3]) {
                                            return false;
                                        }
                                        m2++;
                                        m3++;
                                    }
                                    return true;
                                }
                                int g2 = mugVar.g();
                                StringBuilder sb = new StringBuilder(59);
                                sb.append("Ran off end of other: 0, ");
                                sb.append(g);
                                sb.append(", ");
                                sb.append(g2);
                                throw new IllegalArgumentException(sb.toString());
                            }
                            int g3 = g();
                            StringBuilder sb2 = new StringBuilder(40);
                            sb2.append("Length too large: ");
                            sb2.append(g);
                            sb2.append(g3);
                            throw new IllegalArgumentException(sb2.toString());
                        }
                        return false;
                    }
                    return obj.equals(this);
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public int g() {
        return this.b.length;
    }

    public final int hashCode() {
        int i = this.a;
        if (i == 0) {
            int g = g();
            int m = m();
            int i2 = g;
            for (int i3 = m; i3 < m + g; i3++) {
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

    public byte k(int i) {
        return this.b[i];
    }

    public int m() {
        return 0;
    }

    public final String toString() {
        mug tsgVar;
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int g = g();
        if (g() <= 50) {
            concat = yhh.a(this);
        } else {
            int l = l(0, 47, g());
            if (l == 0) {
                tsgVar = c;
            } else {
                tsgVar = new tsg(this.b, m(), l);
            }
            concat = yhh.a(tsgVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(g);
        sb.append(" contents=\"");
        return w50.k(sb, concat, "\">");
    }
}
