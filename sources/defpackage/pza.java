package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class pza {
    public final long a;
    public final int b;

    public pza(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static pza a(int i, long j) {
        return new pza(j, i);
    }

    public static pza b(y57 y57Var) {
        if (y57Var == null) {
            return null;
        }
        TLRPC.Message message = y57Var.k;
        if (message != null && ((message.isThreadMessage || y57Var.k3()) && y57Var.k.fwd_from != null)) {
            return new pza(y57Var.Z0(), y57Var.k.fwd_from.saved_from_msg_id);
        }
        return new pza(y57.B0(y57Var.k), y57Var.e1());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pza) {
            pza pzaVar = (pza) obj;
            if (pzaVar.a == this.a && pzaVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
