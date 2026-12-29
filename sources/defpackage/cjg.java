package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class cjg implements Serializable, Iterable {
    public static final cjg c = new cjg(epg.b);
    public static final pig d;
    public int a = 0;
    public final byte[] b;

    static {
        ?? r0;
        if (mgg.a()) {
            r0 = new Object();
        } else {
            r0 = new Object();
        }
        d = r0;
    }

    public cjg(byte[] bArr) {
        this.b = bArr;
    }

    public static cjg g(int i, int i2, byte[] bArr) {
        return new cjg(d.c(i, i2, bArr));
    }

    public final int c() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof cjg) && size() == ((cjg) obj).size()) {
                if (size() != 0) {
                    if (obj instanceof cjg) {
                        cjg cjgVar = (cjg) obj;
                        int i = this.a;
                        int i2 = cjgVar.a;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int size = size();
                            if (size <= cjgVar.size()) {
                                if (size <= cjgVar.size()) {
                                    byte[] bArr = cjgVar.b;
                                    int c2 = c() + size;
                                    int c3 = c();
                                    int c4 = cjgVar.c();
                                    while (c3 < c2) {
                                        if (this.b[c3] != bArr[c4]) {
                                            return false;
                                        }
                                        c3++;
                                        c4++;
                                    }
                                    return true;
                                }
                                int size2 = cjgVar.size();
                                StringBuilder sb = new StringBuilder(59);
                                sb.append("Ran off end of other: 0, ");
                                sb.append(size);
                                sb.append(", ");
                                sb.append(size2);
                                throw new IllegalArgumentException(sb.toString());
                            }
                            int size3 = size();
                            StringBuilder sb2 = new StringBuilder(40);
                            sb2.append("Length too large: ");
                            sb2.append(size);
                            sb2.append(size3);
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

    public final byte h(int i) {
        return this.b[i];
    }

    public final int hashCode() {
        int i = this.a;
        if (i == 0) {
            int size = size();
            int c2 = c();
            int i2 = size;
            for (int i3 = c2; i3 < c2 + size; i3++) {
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

    public final int size() {
        return this.b.length;
    }

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }
}
