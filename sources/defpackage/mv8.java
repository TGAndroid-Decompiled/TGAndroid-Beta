package defpackage;

import java.util.Arrays;
public final class mv8 extends ks5 {
    public final String b;
    public final byte[] c;

    public mv8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && mv8.class == obj.getClass()) {
                mv8 mv8Var = (mv8) obj;
                if (this.b.equals(mv8Var.b) && Arrays.equals(this.c, mv8Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + du2.k(527, 31, this.b);
    }

    @Override
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
