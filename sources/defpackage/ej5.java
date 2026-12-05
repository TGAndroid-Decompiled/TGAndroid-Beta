package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class ej5 {
    public final long a;
    public final int b;

    public ej5(TLRPC.Message message) {
        long B0 = e97.B0(message);
        int i = message.id;
        this.a = B0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ej5.class == obj.getClass()) {
            ej5 ej5Var = (ej5) obj;
            if (this.a == ej5Var.a && this.b == ej5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
