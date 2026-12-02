package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class vi5 {
    public final long a;
    public final int b;

    public vi5(TLRPC.Message message) {
        long B0 = t87.B0(message);
        int i = message.id;
        this.a = B0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vi5.class == obj.getClass()) {
            vi5 vi5Var = (vi5) obj;
            if (this.a == vi5Var.a && this.b == vi5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
