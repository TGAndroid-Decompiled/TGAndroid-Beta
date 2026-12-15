package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class nl5 {
    public final long a;
    public final int b;

    public nl5(TLRPC.Message message) {
        long B0 = db7.B0(message);
        int i = message.id;
        this.a = B0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && nl5.class == obj.getClass()) {
            nl5 nl5Var = (nl5) obj;
            if (this.a == nl5Var.a && this.b == nl5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
