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

    public static h5b b(xa7 xa7Var) {
        if (xa7Var == null) {
            return null;
        }
        TLRPC.Message message = xa7Var.k;
        if (message != null && ((message.isThreadMessage || xa7Var.x3()) && xa7Var.k.fwd_from != null)) {
            return new h5b(xa7Var.d1(), xa7Var.k.fwd_from.saved_from_msg_id);
        }
        return new h5b(xa7.E0(xa7Var.k), xa7Var.j1());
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
