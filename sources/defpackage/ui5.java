package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class ui5 {
    public final long a;
    public final int b;

    public ui5(TLRPC.Message message) {
        long B0 = s87.B0(message);
        int i = message.id;
        this.a = B0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ui5.class == obj.getClass()) {
            ui5 ui5Var = (ui5) obj;
            if (this.a == ui5Var.a && this.b == ui5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
