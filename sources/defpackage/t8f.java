package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
public class t8f implements Serializable, Iterable {
    public static final t8f c = new t8f(hef.b);
    public static final p7f d;
    public int a = 0;
    public final byte[] b;

    static {
        wld wldVar;
        if (k4f.a()) {
            wldVar = new wld((byte) 4);
        } else {
            wldVar = new Object();
        }
        d = wldVar;
    }

    public t8f(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static t8f j(int i, int i2, byte[] bArr) {
        l(i, i + i2, bArr.length);
        return new t8f(d.a(i, i2, bArr));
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

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof t8f) && g() == ((t8f) obj).g()) {
                if (g() != 0) {
                    if (obj instanceof t8f) {
                        t8f t8fVar = (t8f) obj;
                        int i = this.a;
                        int i2 = t8fVar.a;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int g = g();
                            if (g <= t8fVar.g()) {
                                if (g <= t8fVar.g()) {
                                    byte[] bArr = t8fVar.b;
                                    int m = m() + g;
                                    int m2 = m();
                                    int m3 = t8fVar.m();
                                    while (m2 < m) {
                                        if (this.b[m2] != bArr[m3]) {
                                            return false;
                                        }
                                        m2++;
                                        m3++;
                                    }
                                    return true;
                                }
                                int g2 = t8fVar.g();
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

    public byte f(int i) {
        return this.b[i];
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
        return new n71(this);
    }

    public byte k(int i) {
        return this.b[i];
    }

    public int m() {
        return 0;
    }

    public final String toString() {
        t8f a7fVar;
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int g = g();
        if (g() <= 50) {
            concat = vvf.a(this);
        } else {
            int l = l(0, 47, g());
            if (l == 0) {
                a7fVar = c;
            } else {
                a7fVar = new a7f(this.b, m(), l);
            }
            concat = vvf.a(a7fVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(g);
        sb.append(" contents=\"");
        return y40.k(sb, concat, "\">");
    }
}
