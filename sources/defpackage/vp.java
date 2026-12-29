package defpackage;

import j$.util.Objects;
import java.util.Arrays;
public final class vp extends ms5 {
    public final String b;
    public final String c;
    public final short d;
    public final byte[] e;

    public vp(int i, String str, String str2, byte[] bArr) {
        super("APIC");
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = bArr;
    }

    @Override
    public final void b(a17 a17Var) {
        a17Var.a(this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && vp.class == obj.getClass()) {
                vp vpVar = (vp) obj;
                if (this.d == vpVar.d && this.b.equals(vpVar.b) && Objects.equals(this.c, vpVar.c) && Arrays.equals(this.e, vpVar.e)) {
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
        int k = eu2.k((527 + this.d) * 31, 31, this.b);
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
