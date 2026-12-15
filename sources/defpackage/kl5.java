package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class kl5 {
    public final long a;
    public final int b;

    public kl5(TLRPC.Message message) {
        long B0 = ab7.B0(message);
        int i = message.id;
        this.a = B0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kl5.class == obj.getClass()) {
            kl5 kl5Var = (kl5) obj;
            if (this.a == kl5Var.a && this.b == kl5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
