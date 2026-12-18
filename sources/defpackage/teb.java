package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class teb {
    public final long a;
    public final int b;

    public teb(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static teb a(int i, long j) {
        return new teb(j, i);
    }

    public static teb b(ug7 ug7Var) {
        if (ug7Var == null) {
            return null;
        }
        TLRPC.Message message = ug7Var.k;
        if (message != null && ((message.isThreadMessage || ug7Var.p3()) && ug7Var.k.fwd_from != null)) {
            return new teb(ug7Var.a1(), ug7Var.k.fwd_from.saved_from_msg_id);
        }
        return new teb(ug7.B0(ug7Var.k), ug7Var.f1());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof teb) {
            teb tebVar = (teb) obj;
            if (tebVar.a == this.a && tebVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
