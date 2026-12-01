package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class ai5 {
    public final long a;
    public final int b;

    public ai5(TLRPC.Message message) {
        long B0 = z77.B0(message);
        int i = message.id;
        this.a = B0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ai5.class == obj.getClass()) {
            ai5 ai5Var = (ai5) obj;
            if (this.a == ai5Var.a && this.b == ai5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
