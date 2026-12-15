package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class il5 {
    public final long a;
    public final int b;

    public il5(TLRPC.Message message) {
        long B0 = xa7.B0(message);
        int i = message.id;
        this.a = B0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && il5.class == obj.getClass()) {
            il5 il5Var = (il5) obj;
            if (this.a == il5Var.a && this.b == il5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
