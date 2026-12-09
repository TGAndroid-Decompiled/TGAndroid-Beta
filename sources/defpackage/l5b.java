package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class l5b {
    public final long a;
    public final int b;

    public l5b(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static l5b a(int i, long j) {
        return new l5b(j, i);
    }

    public static l5b b(pa7 pa7Var) {
        if (pa7Var == null) {
            return null;
        }
        TLRPC.Message message = pa7Var.k;
        if (message != null && ((message.isThreadMessage || pa7Var.l3()) && pa7Var.k.fwd_from != null)) {
            return new l5b(pa7Var.a1(), pa7Var.k.fwd_from.saved_from_msg_id);
        }
        return new l5b(pa7.B0(pa7Var.k), pa7Var.f1());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l5b) {
            l5b l5bVar = (l5b) obj;
            if (l5bVar.a == this.a && l5bVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
