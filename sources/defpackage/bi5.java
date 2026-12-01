package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class bi5 {
    public final long a;
    public final int b;

    public bi5(TLRPC.Message message) {
        long B0 = a87.B0(message);
        int i = message.id;
        this.a = B0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && bi5.class == obj.getClass()) {
            bi5 bi5Var = (bi5) obj;
            if (this.a == bi5Var.a && this.b == bi5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
