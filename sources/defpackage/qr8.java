package defpackage;

import java.util.Arrays;
public final class qr8 extends wo5 {
    public final String b;
    public final byte[] c;

    public qr8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && qr8.class == obj.getClass()) {
                qr8 qr8Var = (qr8) obj;
                if (this.b.equals(qr8Var.b) && Arrays.equals(this.c, qr8Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + et2.j(527, 31, this.b);
    }

    @Override
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
