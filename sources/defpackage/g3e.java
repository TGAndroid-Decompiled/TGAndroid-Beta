package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class g3e implements Serializable, Iterable {
    public static final g3e c = new g3e(g9e.b);
    public static final t2e d;
    public int a = 0;
    public final byte[] b;

    static {
        ?? r0;
        if (p0e.a()) {
            r0 = new Object();
        } else {
            r0 = new Object();
        }
        d = r0;
    }

    public g3e(byte[] bArr) {
        this.b = bArr;
    }

    public static g3e g(int i, int i2, byte[] bArr) {
        return new g3e(d.c(i, i2, bArr));
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof g3e) && size() == ((g3e) obj).size()) {
                if (size() != 0) {
                    if (obj instanceof g3e) {
                        g3e g3eVar = (g3e) obj;
                        int i = this.a;
                        int i2 = g3eVar.a;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int size = size();
                            if (size <= g3eVar.size()) {
                                if (size <= g3eVar.size()) {
                                    byte[] bArr = g3eVar.b;
                                    int f = f() + size;
                                    int f2 = f();
                                    int f3 = g3eVar.f();
                                    while (f2 < f) {
                                        if (this.b[f2] != bArr[f3]) {
                                            return false;
                                        }
                                        f2++;
                                        f3++;
                                    }
                                    return true;
                                }
                                int size2 = g3eVar.size();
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

    public final int f() {
        return 0;
    }

    public final int hashCode() {
        int i = this.a;
        if (i == 0) {
            int size = size();
            int f = f();
            int i2 = size;
            for (int i3 = f; i3 < f + size; i3++) {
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

    public final byte j(int i) {
        return this.b[i];
    }

    public final int size() {
        return this.b.length;
    }

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }
}
