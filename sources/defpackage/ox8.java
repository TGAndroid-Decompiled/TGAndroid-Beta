package defpackage;

import java.util.Arrays;
public final class ox8 extends us5 {
    public final String b;
    public final byte[] c;

    public ox8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ox8.class == obj.getClass()) {
                ox8 ox8Var = (ox8) obj;
                if (this.b.equals(ox8Var.b) && Arrays.equals(this.c, ox8Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + xu2.h(527, 31, this.b);
    }

    @Override
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
