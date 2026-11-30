package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
public class o51 implements Iterable, Serializable {
    public static final o51 c = new o51(st5.b);
    public static final n51 d;
    public int a = 0;
    public final byte[] b;

    static {
        n51 uefVar;
        if (xj.a()) {
            uefVar = new jnf((byte) 14);
        } else {
            uefVar = new uef((byte) 14);
        }
        d = uefVar;
    }

    public o51(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int i(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) < 0) {
            if (i >= 0) {
                if (i2 < i) {
                    js3.g(b00.h(i, i2, "Beginning index larger than ending index: ", ", "));
                    return 0;
                }
                js3.g(b00.h(i2, i3, "End index: ", " >= "));
                return 0;
            }
            js3.g(se4.o(i, "Beginning index: ", " < 0"));
            return 0;
        }
        return i4;
    }

    public static o51 j(int i, int i2, byte[] bArr) {
        i(i, i + i2, bArr.length);
        return new o51(d.g(i, i2, bArr));
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof o51) && size() == ((o51) obj).size()) {
                if (size() != 0) {
                    if (obj instanceof o51) {
                        o51 o51Var = (o51) obj;
                        int i = this.a;
                        int i2 = o51Var.a;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int size = size();
                            if (size <= o51Var.size()) {
                                if (size <= o51Var.size()) {
                                    byte[] bArr = o51Var.b;
                                    int l = l() + size;
                                    int l2 = l();
                                    int l3 = o51Var.l();
                                    while (l2 < l) {
                                        if (this.b[l2] == bArr[l3]) {
                                            l2++;
                                            l3++;
                                        }
                                    }
                                    return true;
                                }
                                p4d.h(o51Var.size(), jl9.l(size, "Ran off end of other: 0, ", ", "));
                                return false;
                            }
                            p4d.c(size, size());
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
        return new l51(this);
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
        o51 m51Var;
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            concat = q4f.a(this);
        } else {
            int i = i(0, 47, size());
            if (i == 0) {
                m51Var = c;
            } else {
                m51Var = new m51(this.b, l(), i);
            }
            concat = q4f.a(m51Var).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return b00.k(sb, concat, "\">");
    }
}
