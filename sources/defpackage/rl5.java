package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class rl5 {
    public final long a;
    public final int b;

    public rl5(TLRPC.Message message) {
        long E0 = dc7.E0(message);
        int i = message.id;
        this.a = E0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rl5.class == obj.getClass()) {
            rl5 rl5Var = (rl5) obj;
            if (this.a == rl5Var.a && this.b == rl5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
