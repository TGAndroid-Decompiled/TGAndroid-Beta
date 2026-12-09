package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class ok5 {
    public final long a;
    public final int b;

    public ok5(TLRPC.Message message) {
        long B0 = pa7.B0(message);
        int i = message.id;
        this.a = B0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ok5.class == obj.getClass()) {
            ok5 ok5Var = (ok5) obj;
            if (this.a == ok5Var.a && this.b == ok5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
