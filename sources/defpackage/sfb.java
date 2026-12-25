package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class sfb {
    public final long a;
    public final int b;

    public sfb(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static sfb a(int i, long j) {
        return new sfb(j, i);
    }

    public static sfb b(qh7 qh7Var) {
        if (qh7Var == null) {
            return null;
        }
        TLRPC.Message message = qh7Var.k;
        if (message != null && ((message.isThreadMessage || qh7Var.w3()) && qh7Var.k.fwd_from != null)) {
            return new sfb(qh7Var.d1(), qh7Var.k.fwd_from.saved_from_msg_id);
        }
        return new sfb(qh7.E0(qh7Var.k), qh7Var.i1());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sfb) {
            sfb sfbVar = (sfb) obj;
            if (sfbVar.a == this.a && sfbVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
