package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class ug5 {
    public final long a;
    public final int b;

    public ug5(TLRPC.Message message) {
        long B0 = s67.B0(message);
        int i = message.id;
        this.a = B0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ug5.class == obj.getClass()) {
            ug5 ug5Var = (ug5) obj;
            if (this.a == ug5Var.a && this.b == ug5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
