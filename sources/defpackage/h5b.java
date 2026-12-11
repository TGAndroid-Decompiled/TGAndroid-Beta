package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class h5b {
    public final long a;
    public final int b;

    public h5b(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static h5b a(int i, long j) {
        return new h5b(j, i);
    }

    public static h5b b(ca7 ca7Var) {
        if (ca7Var == null) {
            return null;
        }
        TLRPC.Message message = ca7Var.k;
        if (message != null && ((message.isThreadMessage || ca7Var.l3()) && ca7Var.k.fwd_from != null)) {
            return new h5b(ca7Var.a1(), ca7Var.k.fwd_from.saved_from_msg_id);
        }
        return new h5b(ca7.B0(ca7Var.k), ca7Var.f1());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h5b) {
            h5b h5bVar = (h5b) obj;
            if (h5bVar.a == this.a && h5bVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
