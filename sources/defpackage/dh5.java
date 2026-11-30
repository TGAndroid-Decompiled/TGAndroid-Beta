package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class dh5 {
    public final long a;
    public final int b;

    public dh5(TLRPC.Message message) {
        long B0 = a77.B0(message);
        int i = message.id;
        this.a = B0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dh5.class == obj.getClass()) {
            dh5 dh5Var = (dh5) obj;
            if (this.a == dh5Var.a && this.b == dh5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
