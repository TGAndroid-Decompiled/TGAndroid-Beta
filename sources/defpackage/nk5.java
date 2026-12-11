package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class nk5 {
    public final long a;
    public final int b;

    public nk5(TLRPC.Message message) {
        long B0 = ca7.B0(message);
        int i = message.id;
        this.a = B0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && nk5.class == obj.getClass()) {
            nk5 nk5Var = (nk5) obj;
            if (this.a == nk5Var.a && this.b == nk5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
