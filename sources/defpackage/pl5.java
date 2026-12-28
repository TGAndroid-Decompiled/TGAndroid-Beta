package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class pl5 {
    public final long a;
    public final int b;

    public pl5(TLRPC.Message message) {
        long E0 = xa7.E0(message);
        int i = message.id;
        this.a = E0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pl5.class == obj.getClass()) {
            pl5 pl5Var = (pl5) obj;
            if (this.a == pl5Var.a && this.b == pl5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
