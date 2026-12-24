package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class t8b {
    public final long a;
    public final int b;

    public t8b(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static t8b a(int i, long j) {
        return new t8b(j, i);
    }

    public static t8b b(fc7 fc7Var) {
        if (fc7Var == null) {
            return null;
        }
        TLRPC.Message message = fc7Var.k;
        if (message != null && ((message.isThreadMessage || fc7Var.u3()) && fc7Var.k.fwd_from != null)) {
            return new t8b(fc7Var.d1(), fc7Var.k.fwd_from.saved_from_msg_id);
        }
        return new t8b(fc7.E0(fc7Var.k), fc7Var.i1());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t8b) {
            t8b t8bVar = (t8b) obj;
            if (t8bVar.a == this.a && t8bVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
