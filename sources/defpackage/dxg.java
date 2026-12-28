package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
public class dxg implements Iterable, Serializable {
    public static final dxg c = new dxg(l5h.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = iug.a;
    }

    public dxg(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int k(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) < 0) {
            if (i >= 0) {
                if (i2 < i) {
                    as3.f(h50.h(i, i2, "Beginning index larger than ending index: ", ", "));
                    return 0;
                }
                as3.f(h50.h(i2, i3, "End index: ", " >= "));
                return 0;
            }
            as3.f(rh4.p(i, "Beginning index: ", " < 0"));
            return 0;
        }
        return i4;
    }

    public static dxg l(int i, int i2, byte[] bArr) {
        k(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new dxg(bArr2);
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof dxg) && h() == ((dxg) obj).h()) {
                if (h() != 0) {
                    if (obj instanceof dxg) {
                        dxg dxgVar = (dxg) obj;
                        int i = this.a;
                        int i2 = dxgVar.a;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int h = h();
                            if (h <= dxgVar.h()) {
                                if (h <= dxgVar.h()) {
                                    byte[] bArr = dxgVar.b;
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
                                ji6.l(h50.h(h, dxgVar.h(), "Ran off end of other: 0, ", ", "));
                                return false;
                            }
                            i1g.b(h, h());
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
        return new d71(this);
    }

    public final String toString() {
        dxg iwgVar;
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int h = h();
        if (h() <= 50) {
            concat = b8i.a(this);
        } else {
            int k = k(0, 47, h());
            if (k == 0) {
                iwgVar = c;
            } else {
                iwgVar = new iwg(k, this.b);
            }
            concat = b8i.a(iwgVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(h);
        sb.append(" contents=\"");
        return h50.k(sb, concat, "\">");
    }
}
