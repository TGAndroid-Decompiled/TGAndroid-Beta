package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class h4b {
    public final long a;
    public final int b;

    public h4b(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static h4b a(int i, long j) {
        return new h4b(j, i);
    }

    public static h4b b(e97 e97Var) {
        if (e97Var == null) {
            return null;
        }
        TLRPC.Message message = e97Var.k;
        if (message != null && ((message.isThreadMessage || e97Var.l3()) && e97Var.k.fwd_from != null)) {
            return new h4b(e97Var.a1(), e97Var.k.fwd_from.saved_from_msg_id);
        }
        return new h4b(e97.B0(e97Var.k), e97Var.f1());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h4b) {
            h4b h4bVar = (h4b) obj;
            if (h4bVar.a == this.a && h4bVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
