package defpackage;

import j$.util.Objects;
import java.util.Arrays;
public final class iq extends zx5 {
    public final String b;
    public final String c;
    public final short d;
    public final byte[] e;

    public iq(int i, String str, String str2, byte[] bArr) {
        super("APIC");
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = bArr;
    }

    @Override
    public final void b(r67 r67Var) {
        r67Var.a(this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && iq.class == obj.getClass()) {
                iq iqVar = (iq) obj;
                if (this.d == iqVar.d && this.b.equals(iqVar.b) && Objects.equals(this.c, iqVar.c) && Arrays.equals(this.e, iqVar.e)) {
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
        int k = sw2.k((527 + this.d) * 31, 31, this.b);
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
