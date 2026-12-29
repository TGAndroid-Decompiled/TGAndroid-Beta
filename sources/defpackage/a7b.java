package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class a7b {
    public final long a;
    public final int b;

    public a7b(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static a7b a(int i, long j) {
        return new a7b(j, i);
    }

    public static a7b b(dc7 dc7Var) {
        if (dc7Var == null) {
            return null;
        }
        TLRPC.Message message = dc7Var.k;
        if (message != null && ((message.isThreadMessage || dc7Var.y3()) && dc7Var.k.fwd_from != null)) {
            return new a7b(dc7Var.d1(), dc7Var.k.fwd_from.saved_from_msg_id);
        }
        return new a7b(dc7.E0(dc7Var.k), dc7Var.j1());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a7b) {
            a7b a7bVar = (a7b) obj;
            if (a7bVar.a == this.a && a7bVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
