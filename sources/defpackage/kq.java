package defpackage;

import j$.util.Objects;
import java.util.Arrays;
public final class kq extends iy5 {
    public final String b;
    public final String c;
    public final short d;
    public final byte[] e;

    public kq(int i, String str, String str2, byte[] bArr) {
        super("APIC");
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = bArr;
    }

    @Override
    public final void b(y67 y67Var) {
        y67Var.a(this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && kq.class == obj.getClass()) {
                kq kqVar = (kq) obj;
                if (this.d == kqVar.d && this.b.equals(kqVar.b) && Objects.equals(this.c, kqVar.c) && Arrays.equals(this.e, kqVar.e)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int k = ax2.k((527 + this.d) * 31, 31, this.b);
        String str = this.c;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        return Arrays.hashCode(this.e) + ((k + i) * 31);
    }

    @Override
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", description=" + this.c;
    }
}
