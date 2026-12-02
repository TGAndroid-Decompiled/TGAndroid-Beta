package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class v2b {
    public final long a;
    public final int b;

    public v2b(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static v2b a(int i, long j) {
        return new v2b(j, i);
    }

    public static v2b b(t87 t87Var) {
        if (t87Var == null) {
            return null;
        }
        TLRPC.Message message = t87Var.k;
        if (message != null && ((message.isThreadMessage || t87Var.k3()) && t87Var.k.fwd_from != null)) {
            return new v2b(t87Var.Z0(), t87Var.k.fwd_from.saved_from_msg_id);
        }
        return new v2b(t87.B0(t87Var.k), t87Var.e1());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v2b) {
            v2b v2bVar = (v2b) obj;
            if (v2bVar.a == this.a && v2bVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
