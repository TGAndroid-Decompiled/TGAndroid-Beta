package defpackage;

import java.io.ByteArrayInputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
public class gqe implements Iterable, Serializable {
    public static final gqe c = new gqe(pse.a);
    public int a = 0;
    public final byte[] b;

    static {
        int i = roe.a;
    }

    public gqe(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int n(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) < 0) {
            if (i >= 0) {
                if (i2 < i) {
                    vu3.g(o40.i(i, i2, "Beginning index larger than ending index: ", ", "));
                    return 0;
                }
                vu3.g(o40.i(i2, i3, "End index: ", " >= "));
                return 0;
            }
            vu3.g(io4.n(i, "Beginning index: ", " < 0"));
            return 0;
        }
        return i4;
    }

    public static gqe o(int i, byte[] bArr) {
        n(0, i, bArr.length);
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        return new gqe(bArr2);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof gqe) && k() == ((gqe) obj).k()) {
                if (k() != 0) {
                    if (obj instanceof gqe) {
                        gqe gqeVar = (gqe) obj;
                        int i = this.a;
                        int i2 = gqeVar.a;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int k = k();
                            if (k <= gqeVar.k()) {
                                if (k <= gqeVar.k()) {
                                    byte[] bArr = gqeVar.b;
                                    int j = j() + k;
                                    int j2 = j();
                                    int j3 = gqeVar.j();
                                    while (j2 < j) {
                                        if (this.b[j2] == bArr[j3]) {
                                            j2++;
                                            j3++;
                                        }
                                    }
                                    return true;
                                }
                                gi6.j(o40.i(k, gqeVar.k(), "Ran off end of other: 0, ", ", "));
                                return false;
                            }
                            oqf.a(k, k());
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
            int k = k();
            int j = j();
            byte[] bArr = pse.a;
            int i2 = k;
            for (int i3 = j; i3 < j + k; i3++) {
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

    public byte i(int i) {
        return this.b[i];
    }

    @Override
    public final Iterator iterator() {
        return new w61(this);
    }

    public int j() {
        return 0;
    }

    public int k() {
        return this.b.length;
    }

    public void l(int i, byte[] bArr) {
        System.arraycopy(this.b, 0, bArr, 0, i);
    }

    public final ByteArrayInputStream m() {
        return new ByteArrayInputStream(this.b, j(), k());
    }

    public final byte[] p() {
        int k = k();
        if (k == 0) {
            return pse.a;
        }
        byte[] bArr = new byte[k];
        l(k, bArr);
        return bArr;
    }

    public final String toString() {
        gqe ppeVar;
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int k = k();
        if (k() <= 50) {
            concat = fif.a(this);
        } else {
            int n = n(0, 47, k());
            if (n == 0) {
                ppeVar = c;
            } else {
                ppeVar = new ppe(this.b, j(), n);
            }
            concat = fif.a(ppeVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(k);
        sb.append(" contents=\"");
        return o40.l(sb, concat, "\">");
    }
}
