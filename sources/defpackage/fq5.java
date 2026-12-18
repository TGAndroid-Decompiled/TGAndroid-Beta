package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class fq5 {
    public final long a;
    public final int b;

    public fq5(TLRPC.Message message) {
        long B0 = ug7.B0(message);
        int i = message.id;
        this.a = B0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fq5.class == obj.getClass()) {
            fq5 fq5Var = (fq5) obj;
            if (this.a == fq5Var.a && this.b == fq5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
