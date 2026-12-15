package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class ll5 {
    public final long a;
    public final int b;

    public ll5(TLRPC.Message message) {
        long B0 = bb7.B0(message);
        int i = message.id;
        this.a = B0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ll5.class == obj.getClass()) {
            ll5 ll5Var = (ll5) obj;
            if (this.a == ll5Var.a && this.b == ll5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
