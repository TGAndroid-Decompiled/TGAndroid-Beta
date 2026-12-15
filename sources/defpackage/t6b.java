package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class t6b {
    public final long a;
    public final int b;

    public t6b(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static t6b a(int i, long j) {
        return new t6b(j, i);
    }

    public static t6b b(xa7 xa7Var) {
        if (xa7Var == null) {
            return null;
        }
        TLRPC.Message message = xa7Var.k;
        if (message != null && ((message.isThreadMessage || xa7Var.m3()) && xa7Var.k.fwd_from != null)) {
            return new t6b(xa7Var.a1(), xa7Var.k.fwd_from.saved_from_msg_id);
        }
        return new t6b(xa7.B0(xa7Var.k), xa7Var.f1());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t6b) {
            t6b t6bVar = (t6b) obj;
            if (t6bVar.a == this.a && t6bVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
