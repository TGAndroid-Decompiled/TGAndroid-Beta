package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class lgb {
    public final long a;
    public final int b;

    public lgb(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static lgb a(int i, long j) {
        return new lgb(j, i);
    }

    public static lgb b(vh7 vh7Var) {
        if (vh7Var == null) {
            return null;
        }
        TLRPC.Message message = vh7Var.k;
        if (message != null && ((message.isThreadMessage || vh7Var.w3()) && vh7Var.k.fwd_from != null)) {
            return new lgb(vh7Var.d1(), vh7Var.k.fwd_from.saved_from_msg_id);
        }
        return new lgb(vh7.E0(vh7Var.k), vh7Var.i1());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lgb) {
            lgb lgbVar = (lgb) obj;
            if (lgbVar.a == this.a && lgbVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
