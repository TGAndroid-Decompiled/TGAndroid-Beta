package defpackage;

import java.util.Arrays;
public final class mp8 extends qn5 {
    public final String b;
    public final byte[] c;

    public mp8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && mp8.class == obj.getClass()) {
                mp8 mp8Var = (mp8) obj;
                if (this.b.equals(mp8Var.b) && Arrays.equals(this.c, mp8Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + ht2.j(527, 31, this.b);
    }

    @Override
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
