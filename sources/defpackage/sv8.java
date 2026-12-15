package defpackage;

import java.util.Arrays;
public final class sv8 extends es5 {
    public final String b;
    public final byte[] c;

    public sv8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && sv8.class == obj.getClass()) {
                sv8 sv8Var = (sv8) obj;
                if (this.b.equals(sv8Var.b) && Arrays.equals(this.c, sv8Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + zu2.h(527, 31, this.b);
    }

    @Override
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
