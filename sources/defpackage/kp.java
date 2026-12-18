package defpackage;

import j$.util.Objects;
import java.util.Arrays;
public final class kp extends bx5 {
    public final String b;
    public final String c;
    public final short d;
    public final byte[] e;

    public kp(int i, String str, String str2, byte[] bArr) {
        super("APIC");
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = bArr;
    }

    @Override
    public final void b(m57 m57Var) {
        m57Var.a(this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && kp.class == obj.getClass()) {
                kp kpVar = (kp) obj;
                if (this.d == kpVar.d && this.b.equals(kpVar.b) && Objects.equals(this.c, kpVar.c) && Arrays.equals(this.e, kpVar.e)) {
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
        int k = xv2.k((527 + this.d) * 31, 31, this.b);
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
