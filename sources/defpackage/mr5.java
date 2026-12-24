package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class mr5 {
    public final long a;
    public final int b;

    public mr5(TLRPC.Message message) {
        long E0 = fi7.E0(message);
        int i = message.id;
        this.a = E0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && mr5.class == obj.getClass()) {
            mr5 mr5Var = (mr5) obj;
            if (this.a == mr5Var.a && this.b == mr5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
