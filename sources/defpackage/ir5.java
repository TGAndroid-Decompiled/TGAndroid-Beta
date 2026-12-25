package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class ir5 {
    public final long a;
    public final int b;

    public ir5(TLRPC.Message message) {
        long E0 = qh7.E0(message);
        int i = message.id;
        this.a = E0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ir5.class == obj.getClass()) {
            ir5 ir5Var = (ir5) obj;
            if (this.a == ir5Var.a && this.b == ir5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
