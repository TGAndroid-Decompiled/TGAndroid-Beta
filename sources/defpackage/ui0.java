package defpackage;

import java.util.Arrays;
public final class ui0 extends wo5 {
    public final byte[] b;

    public ui0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ui0.class == obj.getClass()) {
                ui0 ui0Var = (ui0) obj;
                if (this.a.equals(ui0Var.a) && Arrays.equals(this.b, ui0Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + et2.j(527, 31, this.a);
    }
}
