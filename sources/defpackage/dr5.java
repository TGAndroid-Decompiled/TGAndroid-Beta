package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class dr5 {
    public final long a;
    public final int b;

    public dr5(TLRPC.Message message) {
        long E0 = vh7.E0(message);
        int i = message.id;
        this.a = E0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dr5.class == obj.getClass()) {
            dr5 dr5Var = (dr5) obj;
            if (this.a == dr5Var.a && this.b == dr5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
